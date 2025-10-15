package com.doterp.repository.dot;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.doterp.bean.vendas.Notas;

public interface NotasRepository extends JpaRepository<Notas, Integer> {

//	@Query(value ="select o from RegistroContato o")
//	Page<RegistroContato> pesquisarPage(Pageable pageable);
	
	@Query(value ="select o from Notas o where chave = :chave")
	List<Notas> pesquisar(@Param("chave") String chave);
	
	@Query(value ="select o from Notas o")
	List<Notas> pesquisarTodas();
}
