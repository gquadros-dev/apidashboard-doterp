package com.doterp.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.doterp.bean.dashboard.BodyReq;
import com.doterp.bean.dashboard.FormaPagamento;
import com.doterp.repository.dot.FormaPagamentoRepository;

@Service
public class FormaPagamentoServices {
	
	@Autowired
	private FormaPagamentoRepository repository;
	
	public List<FormaPagamento> findAll(BodyReq body){
		return repository.findAll(body.dataInicial, body.dataFinal, body.codigoUsuario, body.codigoEmpresa);
	}
}

