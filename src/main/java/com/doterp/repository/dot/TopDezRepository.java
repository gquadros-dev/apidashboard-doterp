package com.doterp.repository.dot;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.doterp.bean.dashboard.TopDez;

public interface TopDezRepository extends JpaRepository<TopDez, Integer> {

	@Query(value = "SELECT \r\n"
			+ "	ROW_NUMBER() OVER (ORDER BY ni.xprod) Codigo,\r\n"
			+ "	ni.xprod \"Descricao\",\r\n"
			+ "	sum(ni.qcom)\"QTDE\"\r\n"
			+ "FROM \r\n"
			+ "	notas_itens NI\r\n"
			+ "join \r\n"
			+ "	notas n on n.codigo = ni.codigo_nota \r\n"
			+ "where \r\n"
			+ "	n.status <> 135 \r\n"
			+ "	and n.finalidade = 0  \r\n"
			+ "	and n.codigo_usuario_criacao = :cod_user \r\n"
			+ " and n.codigo_empresa = :cod_empre \r\n"
			+ "	and cast(n.DATA_EMISSAO as DATE) between :DataInicial and :DataFinal \r\n"
			+ "	group by 2 order by 3 desc limit 10", nativeQuery = true)
	List<TopDez> findAll(@Param("DataInicial") Date dataInicial, @Param("DataFinal") Date dataFinal, @Param("cod_user") Integer codUser, @Param("cod_empre") Integer codEmpre);
}
