package com.doterp.controller.dot;

import java.util.concurrent.CompletableFuture;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.doterp.bean.ordem_servico.Foto;
import com.doterp.repository.dot.OrdemServicoFotoRepository;

@RestController
@RequestMapping("/foto")

public class OrdemServicoFotosController {
	
	 private static final Logger LOGGER = LoggerFactory.getLogger(OrdemServicoFotosController.class);

	    @Autowired
	    OrdemServicoFotoRepository obj;

//	    @Async
//	    @GetMapping("/listar")
//	    public CompletableFuture<List<OrdemServico>> pesquisarTodas() {
//	    	CompletableFuture<List<OrdemServico>> completableFuture = new CompletableFuture<List<OrdemServico>>();  
//		    try {
//		    	completableFuture.complete(obj.pesquisarTodas());
//		    	return completableFuture;
//	    	}catch (Exception e) {
//	    		LOGGER.error(e.getMessage());
//	    		return null;
//			}finally {
//	    		completableFuture = null;
//			}
//	    }
//	    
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
//	    
//	    @Async
//	    @PostMapping("/page")
//	    public CompletableFuture<Page<OrdemServico>> pesquisarPagina(Pageable pageable) {
//	    	CompletableFuture<Page<OrdemServico>> completableFuture = new CompletableFuture<Page<OrdemServico>>();  
//	    	try {
//		    	completableFuture.complete(obj.pesquisarPage(pageable));
//		    	return completableFuture;
//	    	}catch (Exception e) {
//	    		LOGGER.error(e.getMessage());
//	    		return null;
//			}finally {
//	    		completableFuture = null;
//			}
//	    }
	    
	    @Async
	    @PostMapping("/merge")
	    public CompletableFuture<String> merge(@RequestBody Foto o) {
	    	CompletableFuture<String> completableFuture = new CompletableFuture<String>();  
	    	try {
	    		obj.save(o);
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
//	    @PostMapping("/mergeList")
//	    public CompletableFuture<List<OrdemServico>> mergeList(@RequestBody List<OrdemServico> o) {
//	    	CompletableFuture<List<OrdemServico>> completableFuture = new CompletableFuture<List<OrdemServico>>();  
//	    	try {
//		    	completableFuture.complete(obj.saveAll(o));
//		    	return completableFuture;
//	    	}catch (Exception e) {
//	    		LOGGER.error(e.getMessage());
//	    		return null;
//			}finally {
//				o = null;
//	    		completableFuture = null;
//			}
//	    }
//	    
//	    @Async
//	    @PostMapping("/delete/{id}")
//	    public CompletableFuture<String> delete(@PathVariable Integer id) {
//	    	CompletableFuture<String> completableFuture = new CompletableFuture<String>();  
//	    	try {
//	    		obj.deleteById(id);
//		    	completableFuture.complete("ok");
//		    	return completableFuture;
//	    	}catch (Exception e) {
//	    		LOGGER.error(e.getMessage());
//	    		completableFuture.complete(e.getMessage());
//		    	return completableFuture;
//			}finally {
//				id = null;
//	    		completableFuture = null;
//			}
//	    }

}
