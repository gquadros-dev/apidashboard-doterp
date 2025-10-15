package com.doterp.repository.dot;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.doterp.bean.dashboard.FormaPagamento;

public interface FormaPagamentoRepository extends JpaRepository<FormaPagamento, Integer>{

	@Query(value = "SELECT \r\n"
			+ "	ROW_NUMBER() OVER (ORDER BY fp.descricao) Codigo,\r\n"
			+ "	fp.descricao \"Descricao\",\r\n"
			+ "	sum( r.valor)\"VALOR\"\r\n"
			+ "FROM notas n\r\n"
			+ "join \r\n"
			+ "	receber r on r.codigo_documento = n.codigo\r\n"
			+ "join \r\n"
			+ "	forma_pagamento fp on fp.codigo = r.codigo_forma_pagamento\r\n"
			+ "where \r\n"
			+ "	n.status <> 135 \r\n"
			+ "	and n.finalidade = 0 \r\n"
			+ "	and n.codigo_empresa = :codEmpre\r\n"
			+ "	and n.codigo_usuario_criacao = :codUser\r\n"
			+ "	and cast(n.DATA_EMISSAO as DATE) between :DataInicial and :DataFinal\r\n"
			+ "group by 2 \r\n"
			+ "order by  2 desc ", nativeQuery = true)
	List<FormaPagamento> findAll(@Param("DataInicial") Date dataInicial, @Param("DataFinal") Date dataFinal, @Param("codUser") Integer codUser, @Param("codEmpre") Integer codEmpre);
}
