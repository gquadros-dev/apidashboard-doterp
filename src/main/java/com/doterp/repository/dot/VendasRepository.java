package com.doterp.repository.dot;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.doterp.bean.dashboard.Vendas;

public interface VendasRepository extends JpaRepository<Vendas, String> {

	@Query(value = "SELECT\r\n"
			+ "	cast(n.data_emissao as Date)\"Data\",\r\n"
			+ "	sum( n.total_vnf)\"Valor\"      \r\n"
			+ "FROM notas n  \r\n"
			+ "	where n.status <> 135\r\n"
			+ "	and n.finalidade = 0 \r\n"
			+ "	and codigo_empresa = :cod_empre\r\n"
			+ "	and codigo_usuario_criacao = :cod_user\r\n"
			+ "	and cast(n.DATA_EMISSAO as DATE) between :DataInicial  and :DataFinal\r\n"
			+ "	group by 1 order by 1", nativeQuery = true)
	List<Vendas> findAll(@Param("DataInicial") Date dataInicial, @Param("DataFinal") Date dataFinal, @Param("cod_user") Integer codUser, @Param("cod_empre") Integer codEmpre);
}
