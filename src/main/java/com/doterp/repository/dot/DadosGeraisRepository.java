package com.doterp.repository.dot;

import java.util.Date;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.doterp.bean.dashboard.Dados_1;


public interface DadosGeraisRepository extends JpaRepository<Dados_1, Integer> {	
	@Query(value = "SELECT \r\n"
			+ " 1 as codigo, \r\n"
			+ "	COALESCE( sum(N.total_vnf),0)\"TotalVendas\",\r\n"
			+ "	COALESCE( count(n.codigo),0)\"NumerodeVendas\",\r\n"
			+ "	COALESCE( sum(n.total_vdesc),0)\"TotalDesconto\",\r\n"
			+ "	COALESCE( sum(n.total_voutro),0)\"TotalAcrescimo\",\r\n"
			+ " 0.0 as QtdeProdutosVendidos\r\n"
			+ "FROM NOTAS N\r\n"
			+ "where \r\n"
			+ "	n.status <> 135 \r\n"
			+ "	and n.finalidade = 0\r\n"
			+ "	and codigo_empresa = :cod_empre\r\n"
			+ "	and codigo_usuario_criacao = :cod_user\r\n"
			+ "	and cast(n.DATA_EMISSAO as DATE) between :DataInicial and :DataFinal", nativeQuery = true)
	Dados_1 find1(@Param("DataInicial") Date dataInicial, @Param("DataFinal") Date dataFinal, @Param("cod_user") Integer codUser, @Param("cod_empre") Integer codEmpre);
	
	@Query(value = "SELECT \r\n"
			+ " 1 as codigo, \r\n"
			+ "	COALESCE( sum(N.total_vnf),0)\"TotalVendas\",\r\n"
			+ "	COALESCE( count(n.codigo),0)\"NumerodeVendas\",\r\n"
			+ "	0.0 as TotalDesconto,\r\n"
			+ "	0.0 as TotalAcrescimo,\r\n"
			+ " 0.0 as QtdeProdutosVendidos\r\n"
			+ "FROM NOTAS N\r\n"
			+ "where \r\n"
			+ "	n.status = 135 \r\n"
			+ "	and n.finalidade = 0\r\n"
			+ "	and n.codigo_empresa = :cod_empre \r\n"
			+ "	and n.codigo_usuario_criacao = :cod_user\r\n"
			+ "	and cast(n.DATA_EMISSAO as DATE) between :DataInicial and :DataFinal", nativeQuery = true)
	Dados_1 find2(@Param("DataInicial") Date dataInicial, @Param("DataFinal") Date dataFinal, @Param("cod_user") Integer codUser, @Param("cod_empre") Integer codEmpre);
	
	@Query(value = "SELECT\r\n"	
			+ " 1 as codigo, \r\n"
			+ "	0.0 as TotalVendas,\r\n"
			+ "	0.0 as NumerodeVendas,\r\n"
			+ "	0.0 as TotalDesconto,\r\n"
			+ "	0.0 as TotalAcrescimo,\r\n"
			+ "	COALESCE( sum(ni.qcom),0)\"QtdeProdutosVendidos\"\r\n"
			+ "FROM notas_itens NI\r\n"
			+ "join notas n on n.codigo = ni.codigo_nota\r\n"
			+ "where \r\n"
			+ "	n.status <> 135  \r\n"
			+ "	and n.finalidade = 0 \r\n"
			+ "	and n.codigo_empresa = :cod_empre \r\n"
			+ "	and n.codigo_usuario_criacao = :cod_user\r\n"
			+ "	and cast(n.DATA_EMISSAO as DATE) between :DataInicial and :DataFinal", nativeQuery = true)
	Dados_1 find3(@Param("DataInicial") Date dataInicial, @Param("DataFinal") Date dataFinal, @Param("cod_user") Integer codUser, @Param("cod_empre") Integer codEmpre);
}
