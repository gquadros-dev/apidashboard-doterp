package com.doterp.controller.dot;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.scheduling.annotation.Async;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.doterp.bean.ordem_servico.OrdemServico;
import com.doterp.bean.ordem_servico.OrdemServicoUpdate;
import com.doterp.repository.dot.OrdemServicoRepository;

@RestController
@RequestMapping("/servico")

public class OrdemServicoController {
	
	 private static final Logger LOGGER = LoggerFactory.getLogger(OrdemServicoController.class);

	    @Autowired
	    OrdemServicoRepository obj;

	    @Async
	    @GetMapping("/listar")
	    public CompletableFuture<List<OrdemServico>> pesquisarTodas() {
	    	CompletableFuture<List<OrdemServico>> completableFuture = new CompletableFuture<List<OrdemServico>>();  
		    try {
		    	completableFuture.complete(obj.pesquisarTodas());
		    	return completableFuture;
	    	}catch (Exception e) {
	    		LOGGER.error(e.getMessage());
	    		return null;
			}finally {
	    		completableFuture = null;
			}
	    }
	    
	    @Async
	    @PostMapping("/updateMovel/{codigoItem}/{qtMovel}")
	    public CompletableFuture<String> update(@PathVariable Integer codigoItem, @PathVariable Integer qtMovel) {
	    	CompletableFuture<String> completableFuture = new CompletableFuture<String>();  
	    	try {
	    		obj.alteraquantidadeItens(codigoItem, qtMovel);
		    	completableFuture.complete("ok");
		    	return completableFuture;
	    	}catch (Exception e) {
	    		LOGGER.error(e.getMessage());
	    		completableFuture.complete(e.getMessage());
		    	return completableFuture;
			}finally {
				qtMovel =  null;
				codigoItem =  null;
	    		completableFuture = null;
			}
	    }
	    
	    @Async
	    @PostMapping("/updateOS")
	    public CompletableFuture<String> updateOS(@RequestBody OrdemServicoUpdate o) {
	    	CompletableFuture<String> completableFuture = new CompletableFuture<String>();  
	    	try {
	    		obj.alteraOS(o.getDataHoraEmissao(), o.getDataHoraFechamento(), o.getObservacoes(), o.getEmail(), o.getTelefone(), o.getCodigo());
		    	completableFuture.complete("ok");
		    	return completableFuture;
	    	}catch (Exception e) {
	    		LOGGER.error(e.getMessage());
	    		return null;
			}finally {
				o = null;
	    		completableFuture = null;
			}
	    }
	    
	    
//	    @Async
//	    @PostMapping("/bean")
//	    public CompletableFuture<OrdemServico> pesquisaEmpresa() {
//	    	CompletableFuture<OrdemServico> completableFuture = new CompletableFuture<OrdemServico>();  
//	    	try {
//		    	completableFuture.complete(obj.getById(1));
//		    	return completableFuture;
//	    	}catch (Exception e) {
//	    		LOGGER.error(e.getMessage());
//	    		return null;
//			}finally {
//	    		completableFuture = null;
//			}
//	    }
	    
	    @Async
	    @PostMapping("/page")
	    public CompletableFuture<Page<OrdemServico>> pesquisarPagina(Pageable pageable) {
	    	CompletableFuture<Page<OrdemServico>> completableFuture = new CompletableFuture<Page<OrdemServico>>();  
	    	try {
		    	completableFuture.complete(obj.pesquisarPage(pageable));
		    	return completableFuture;
	    	}catch (Exception e) {
	    		LOGGER.error(e.getMessage());
	    		return null;
			}finally {
	    		completableFuture = null;
			}
	    }
	    
	    @Async
	    @PostMapping("/merge")
	    public CompletableFuture<OrdemServico> merge(@RequestBody OrdemServico o) {
	    	CompletableFuture<OrdemServico> completableFuture = new CompletableFuture<OrdemServico>();  
	    	try {
		    	completableFuture.complete(obj.save(o));
		    	return completableFuture;
	    	}catch (Exception e) {
	    		LOGGER.error(e.getMessage());
	    		return null;
			}finally {
				o = null;
	    		completableFuture = null;
			}
	    }
	    
	    @Async
	    @PostMapping("/mergeList")
	    public CompletableFuture<List<OrdemServico>> mergeList(@RequestBody List<OrdemServico> o) {
	    	CompletableFuture<List<OrdemServico>> completableFuture = new CompletableFuture<List<OrdemServico>>();  
	    	try {
		    	completableFuture.complete(obj.saveAll(o));
		    	return completableFuture;
	    	}catch (Exception e) {
	    		LOGGER.error(e.getMessage());
	    		return null;
			}finally {
				o = null;
	    		completableFuture = null;
			}
	    }
	    
	    @Async
	    @PostMapping("/delete/{id}")
	    public CompletableFuture<String> delete(@PathVariable Integer id) {
	    	CompletableFuture<String> completableFuture = new CompletableFuture<String>();  
	    	try {
	    		obj.deleteById(id);
		    	completableFuture.complete("ok");
		    	return completableFuture;
	    	}catch (Exception e) {
	    		LOGGER.error(e.getMessage());
	    		completableFuture.complete(e.getMessage());
		    	return completableFuture;
			}finally {
				id = null;
	    		completableFuture = null;
			}
	    }

}
