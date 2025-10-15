package com.doterp.controller.dot;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.doterp.bean.vendas.Notas;
import com.doterp.repository.dot.NotasRepository;

@RestController
@RequestMapping("/notas")

public class NotasController {
	
	 private static final Logger LOGGER = LoggerFactory.getLogger(NotasController.class);

	    @Autowired
	    NotasRepository obj;

	    @Async
	    @GetMapping("/listarchave/{chave}")
	    public CompletableFuture<List<Notas>> pesquisar(@PathVariable String chave) {
	    	CompletableFuture<List<Notas>> completableFuture = new CompletableFuture<List<Notas>>();  
		    try {
		    	completableFuture.complete(obj.pesquisar(chave));
		    	System.out.println(obj.pesquisar(chave).get(0).toString());
		    	return completableFuture;
	    	}catch (Exception e) {
	    		LOGGER.error(e.getMessage());
	    		return null;
			}finally {
	    		completableFuture = null;
			}
	    }

	    @Async
	    @GetMapping("/listarnotas")
	    public CompletableFuture<List<Notas>> pesquisarTodas() {
	    	CompletableFuture<List<Notas>> completableFuture = new CompletableFuture<List<Notas>>();  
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
	    
//	    @Async
//	    @PostMapping("/bean")
//	    public CompletableFuture<RegistroContato> pesquisaEmpresa() {
//	    	CompletableFuture<RegistroContato> completableFuture = new CompletableFuture<RegistroContato>();  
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
	    
//	    @Async
//	    @PostMapping("/page")
//	    public CompletableFuture<Page<RegistroContato>> pesquisarPagina(Pageable pageable) {
//	    	CompletableFuture<Page<RegistroContato>> completableFuture = new CompletableFuture<Page<RegistroContato>>();  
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
//	    
//	    @Async
//	    @PostMapping("/merge")
//	    public CompletableFuture<RegistroContato> merge(@RequestBody RegistroContato o) {
//	    	CompletableFuture<RegistroContato> completableFuture = new CompletableFuture<RegistroContato>();  
//	    	try {
//		    	completableFuture.complete(obj.save(o));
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
//	    @PostMapping("/mergeList")
//	    public CompletableFuture<List<RegistroContato>> mergeList(@RequestBody List<RegistroContato> o) {
//	    	CompletableFuture<List<RegistroContato>> completableFuture = new CompletableFuture<List<RegistroContato>>();  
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

}
