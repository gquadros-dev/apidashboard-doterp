package com.doterp.repository.dot;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.doterp.bean.database.Usuario;


@Repository
public interface UserRepository extends JpaRepository<Usuario, Integer> {
	@Query(value ="select o from Usuario o where o.login = :login and ativo = true")
	Usuario pesquisaLogin(@Param("login") String login);
}
