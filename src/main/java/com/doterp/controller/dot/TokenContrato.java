package com.doterp.controller.dot;

import java.util.concurrent.CompletableFuture;

import org.springframework.scheduling.annotation.Async;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.doterp.util.JwtTokenUtil;


@RestController
@RequestMapping("/api")
@CrossOrigin
public class TokenContrato {

	    @Async
	    @GetMapping("/auth/{cnpj}")
	    public CompletableFuture<String> pesquisar(@PathVariable String cnpj ) {
	    	CompletableFuture<String> completableFuture = new CompletableFuture<String>();  
	    	JwtTokenUtil jwtTokenUtil = new JwtTokenUtil();
		    try {
		    	jwtTokenUtil.generateToken("doterptoken", cnpj);

		    	return completableFuture;
	    	}catch (Exception e) {
	    		return null;
			}finally {
	    		completableFuture = null;
			}
	    }
	    

}
