package com.doterp.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.doterp.bean.dashboard.BodyReq;
import com.doterp.bean.dashboard.DadosGerais;
import com.doterp.repository.dot.DadosGeraisRepository;

@Service
public class DadosGeraisServices {
	
	@Autowired
	private DadosGeraisRepository repository;
	
	public DadosGerais findAll(BodyReq body){
		return new DadosGerais(
			repository.find1(body.dataInicial, body.dataFinal, body.codigoUsuario, body.codigoEmpresa), 
			repository.find2(body.dataInicial, body.dataFinal, body.codigoUsuario, body.codigoEmpresa), 
			repository.find3(body.dataInicial, body.dataFinal, body.codigoUsuario, body.codigoEmpresa)
		);
	}
}

