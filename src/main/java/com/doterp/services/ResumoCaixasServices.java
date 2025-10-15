package com.doterp.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.doterp.bean.dashboard.BodyReq;
import com.doterp.bean.dashboard.ResumoCaixa;
import com.doterp.repository.dot.ResumoCaixasRepository;

@Service
public class ResumoCaixasServices {

	@Autowired
	private ResumoCaixasRepository repository;
	
	public List<ResumoCaixa> findAll(BodyReq body) {
		return repository.findAll(body.dataInicial, body.dataFinal);
	}
}
