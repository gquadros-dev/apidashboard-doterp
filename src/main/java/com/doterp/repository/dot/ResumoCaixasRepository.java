package com.doterp.repository.dot;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.doterp.bean.dashboard.ResumoCaixa;

public interface ResumoCaixasRepository extends JpaRepository<ResumoCaixa, Integer>{
	
	@Query(value = "with ResumoCaixas as (    \r\n"
			+ "	select                  \r\n"
			+ "		e.FANTASIA,         \r\n"
			+ "		u.LOGIN,            \r\n"
			+ "		c.CODIGO_USUARIO,   \r\n"
			+ "		c.CODIGO_EMPRESA,   \r\n"
			+ "		coalesce((SELECT sum(X.valor) from CAIXA X WHERE CAST( X.data_movimento AS DATE) between :DataInicial and :DataFinal AND X.codigo_usuario = C.codigo_usuario AND X.tipo = 'A'),0) as ABERTURA,                    \r\n"
			+ "		coalesce((SELECT sum(X.valor) from CAIXA X WHERE CAST( X.data_movimento AS DATE) between :DataInicial and :DataFinal AND X.codigo_usuario = C.codigo_usuario AND X.tipo = 'F'),0)  as FECHAMENTO,                                       \r\n"
			+ "		coalesce((select sum(mc.valor) from movimentacao_conta mc where mc.codigo_usuario = c.codigo_usuario and cast( mc.data AS DATE) between :DataInicial and :DataFinal and mc.tipo_lancamento = 'E' AND MC.STATUS = 'A'),0)  as ENTRADA, \r\n"
			+ "		coalesce((select sum(mc.valor) from movimentacao_conta mc where mc.codigo_usuario = c.codigo_usuario and cast( mc.data AS DATE) between :DataInicial and :DataFinal and mc.tipo_lancamento = 'S' AND MC.STATUS = 'A'),0)  as SAIDA    \r\n"
			+ "	from caixa c                                                      \r\n"
			+ "	join empresa e on e.codigo = c.codigo_empresa                    \r\n"
			+ "	join usuario u on u.codigo = c.codigo_usuario                    \r\n"
			+ "	where cast( c.data_movimento as Date) between :DataInicial and :DataFinal \r\n"
			+ "	GROUP BY 1,2,3,4\r\n"
			+ ") 	SELECT             \r\n"
			+ "		ROW_NUMBER() OVER (ORDER BY fantasia) Codigo,			 	 \r\n"
			+ "		FANTASIA,                                                    \r\n"
			+ "		LOGIN,                                                       \r\n"
			+ "		CODIGO_USUARIO,                                              \r\n"
			+ "		CODIGO_EMPRESA,                                              \r\n"
			+ "		ABERTURA,                                                    \r\n"
			+ "		ENTRADA,                                                     \r\n"
			+ "		SAIDA,                                                       \r\n"
			+ "		ABERTURA + ENTRADA - SAIDA as TOTAL,                         \r\n"
			+ "		FECHAMENTO,                                                  \r\n"
			+ "		FECHAMENTO - (ABERTURA + ENTRADA - SAIDA) AS DIFERENCA       \r\n"
			+ "	FROM ResumoCaixas", nativeQuery = true)
	List<ResumoCaixa> findAll(@Param("DataInicial") Date dataInicial, @Param("DataFinal") Date dataFinal);
}
