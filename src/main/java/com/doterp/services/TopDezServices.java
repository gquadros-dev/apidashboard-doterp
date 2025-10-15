package com.doterp.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.doterp.bean.dashboard.TopDez;
import com.doterp.bean.dashboard.BodyReq;
import com.doterp.repository.dot.TopDezRepository;

@Service
public class TopDezServices {
	
	@Autowired
	private TopDezRepository repository;
	
	public List<TopDez> findAll(BodyReq body){
		return repository.findAll(body.dataInicial, body.dataFinal, body.codigoUsuario, body.codigoEmpresa);
	}
}

