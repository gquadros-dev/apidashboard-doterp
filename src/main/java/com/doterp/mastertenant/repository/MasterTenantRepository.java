package com.doterp.mastertenant.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.doterp.bean.database.Locatario;

@Repository
public interface MasterTenantRepository extends JpaRepository<Locatario, Integer> {
	
	Locatario findBySerialAtivacaoRetaguarda(String clientId);
	
	@Query(value ="select o from Locatario o where ativo = 'S' order by o.id desc")
	List<Locatario> pesquisar();

}
