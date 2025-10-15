package com.doterp.controller.dot;

import java.util.List;

//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.doterp.bean.dashboard.BodyReq;
import com.doterp.bean.dashboard.DadosGerais;
import com.doterp.bean.dashboard.FormaPagamento;
import com.doterp.bean.dashboard.ResumoCaixa;
import com.doterp.bean.dashboard.TopDez;
import com.doterp.bean.dashboard.Vendas;
import com.doterp.errors.ResourceNotFoundException;
import com.doterp.services.DadosGeraisServices;
import com.doterp.services.FormaPagamentoServices;
import com.doterp.services.ResumoCaixasServices;
import com.doterp.services.TopDezServices;
import com.doterp.services.VendasServices;

@RestController
@RequestMapping("/dashboard")

public class DashboardController {
	
//	private static final Logger LOGGER = LoggerFactory.getLogger(DashboardController.class);
	
		@Autowired
		private FormaPagamentoServices FormPagaService;
		
		@PostMapping("/formaPagamento")
		public ResponseEntity<List<FormaPagamento>> findAll(@RequestBody BodyReq body) {
			//try {
				List<FormaPagamento> list = FormPagaService.findAll(body);
				if(list.size() <= 0) {
					throw new ResourceNotFoundException("Não encontrou Formas de Pagamento com esses dados...");
				}
				return ResponseEntity.ok().body(list);				
			//} catch (Exception e) {
			//	LOGGER.error(e.getMessage());
			//	return null;
			//}
		}
		
		@Autowired
		private TopDezServices topDezService;
		
		@PostMapping(path = "/topDez")
		public ResponseEntity<List<TopDez>> findTopDez(@RequestBody BodyReq body){
			//try {
				System.out.println(body.toString());
				List<TopDez> list = topDezService.findAll(body);
				if(list.size() <= 0) {
					throw new ResourceNotFoundException("Não encontrou itens mais vendidos com esses dados...");
				}
				return ResponseEntity.ok().body(list);
			//} catch (Exception e) {
			//	LOGGER.error(e.getMessage());
			//	return null;
			//}
		}

		@Autowired
		private ResumoCaixasServices ResumoCaixasService;
		
		@PostMapping(path = "/resumoCaixas")
		public ResponseEntity<List<ResumoCaixa>> findResumoCaixas(@RequestBody BodyReq body){
			//try {
				List<ResumoCaixa> list = ResumoCaixasService.findAll(body);
				if(list.size() <= 0) {
					throw new ResourceNotFoundException("Não encontrou Resumo de Caixas com esses dados...");
				}
				return ResponseEntity.ok().body(list);
			//} catch (Exception e) {
			//	LOGGER.error(e.getMessage());
			//	return null;
			//}
		}

		@Autowired
		private VendasServices VendasServices;
		
		@PostMapping(path = "/vendas")
		public ResponseEntity<List<Vendas>> findVendas(@RequestBody BodyReq body){
			//try {
				List<Vendas> list = VendasServices.findAll(body);
				if(list.size() <= 0) {
					throw new ResourceNotFoundException("Não encontrou Vendas com esses dados...");
				}
				return ResponseEntity.ok().body(list);
			//} catch (Exception e) {
			//	LOGGER.error(e.getMessage());
			//	return null;
			//}
		}
		
		@Autowired
		private DadosGeraisServices DadosGeraisServices;
		
		@PostMapping(path = "/dadosGerais")
		public ResponseEntity<DadosGerais> findDadosGerais(@RequestBody BodyReq body){
			//try {
				DadosGerais dadosGerais = DadosGeraisServices.findAll(body);
				if(dadosGerais.isNull()) {
					throw new ResourceNotFoundException("Não encontrou Vendas com esses dados...");
				}
				return ResponseEntity.ok().body(dadosGerais);
			//} catch (Exception e) {
			//	LOGGER.error(e.getMessage());
			//	return null;
			//}
		}
}
