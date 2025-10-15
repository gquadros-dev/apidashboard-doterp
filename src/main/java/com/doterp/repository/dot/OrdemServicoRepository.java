package com.doterp.repository.dot;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.doterp.bean.ordem_servico.OrdemServico;

public interface OrdemServicoRepository extends JpaRepository<OrdemServico, Integer> {

	@Query(value ="select o from OrdemServico o")
	Page<OrdemServico> pesquisarPage(Pageable pageable);
	

	@Query(value ="SELECT * "
			+ "FROM ordem_servico os "
			+ "join( "
			+ " SELECT  "
			+ "        os.*, ROW_NUMBER() OVER (PARTITION BY os.codigo_cliente ORDER BY os.codigo DESC) AS rn "
			+ "    FROM  "
			+ "        ordem_servico os "
			+ "    WHERE  "
			+ " os.codigo_cliente IN ( "
			+ "        	SELECT codigo_cliente FROM ordem_servico where status = 1 group by codigo "
			+ "        ) "
			+ ") sub on sub.codigo = os.codigo "
			+ "WHERE rn <= 3 "
			+ "ORDER BY os.codigo_cliente, rn;", nativeQuery = true)
	List<OrdemServico> pesquisarTodas();
	
	
//	@Query(value ="SELECT distinct on (os.codigo) "
//			+ "os.* "
//			+ "FROM ordem_servico os "
//			+ "join ( "
//			+ "select codigo_cliente from ordem_servico where status = 1 group by codigo_cliente "
//			+ ") cli on cli.codigo_cliente = os.codigo_cliente", nativeQuery = true)
//	List<OrdemServico> pesquisarTodas();
	
	
	@Transactional
	@Modifying(clearAutomatically = true)
	@Query(value =" UPDATE ordem_servico_itens SET qcom_movel = :qtMovel WHERE codigo = :codigoItem", nativeQuery = true)
	void alteraquantidadeItens(@Param("codigoItem") Integer codigoItem, @Param("qtMovel") Integer qtMovel);
	
	@Transactional
	@Modifying(clearAutomatically = true)
	@Query(value =" UPDATE ordem_servico SET data_hora_emissao = :dataHoraEmissao, data_hora_fechamento = :dataHoraFechamento, observacoes = :observacoes, email = :email, telefone = :telefone WHERE codigo = :codigo", nativeQuery = true)
	void alteraOS(@Param("dataHoraEmissao") String dataHoraEmissao, @Param("dataHoraFechamento") String dataHoraFechamento, @Param("observacoes") String observacoes, @Param("email") String email, @Param("telefone") String telefone, @Param("codigo") Integer codigo);
	
	
}
