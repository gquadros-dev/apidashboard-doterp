package com.doterp.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.doterp.bean.dashboard.BodyReq;
import com.doterp.bean.dashboard.Vendas;
import com.doterp.repository.dot.VendasRepository;

@Service
public class VendasServices {
	
	@Autowired
	private VendasRepository repository;
	
	public List<Vendas> findAll(BodyReq body){
		return repository.findAll(body.dataInicial, body.dataFinal, body.codigoUsuario, body.codigoEmpresa);
	}
}

