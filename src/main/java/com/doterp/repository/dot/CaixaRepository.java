package com.doterp.repository.dot;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.doterp.bean.vendas.Notas;

public interface CaixaRepository extends JpaRepository<Notas, Integer> {

	
	@Query(value ="select o from Caixa o where data_movimento = :datamovimento")
	List<Notas> pesquisar(@Param("datamovimento") Date datamovimento);
	
}
