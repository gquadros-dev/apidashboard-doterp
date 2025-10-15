package com.doterp.bean.dashboard;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class DadosGerais implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id
	public int Codigo;
	
	private Double vlMinhaVendas;
	private Double QtdeVendas;
	private Double TicketMedio;
	private Double vlTotalDesconto;
	private Double vlTotalAcrescimo;
	private Double tempQtdeVendas;

	private Double vlVendasCanceladas;
	private Double QtdeVendasCanceladas;

	private Double QtdeProdutosVendidos;
	private Double PA;

	public DadosGerais(Dados_1 dados1, Dados_1 dados2, Dados_1 dados3) {
		super();

		this.Codigo = dados1.Codigo;
		this.vlMinhaVendas = dados1.TotalVendas;
		this.QtdeVendas = dados1.NumerodeVendas;
		this.setTicketMedio();
		this.vlTotalDesconto = dados1.TotalDesconto;
		this.vlTotalAcrescimo = dados1.TotalAcrescimo;
		this.tempQtdeVendas = dados1.NumerodeVendas;
		this.vlVendasCanceladas = dados2.TotalVendas;
		this.QtdeVendasCanceladas = dados2.NumerodeVendas;
		this.QtdeProdutosVendidos = dados3.QtdeProdutosVendidos;
		this.setPA();
	}
	
	public boolean isNull() {
		if(this.vlMinhaVendas == null) return true;
		return false;
	}

	public Double getVlMinhaVendas() {
		return vlMinhaVendas;
	}

	public void setVlMinhaVendas(Double vlMinhaVendas) {
		this.vlMinhaVendas = vlMinhaVendas;
	}

	public Double getQtdeVendas() {
		return QtdeVendas;
	}

	public void setQtdeVendas(Double qtdeVendas) {
		QtdeVendas = qtdeVendas;
	}

	public Double getTicketMedio() {
		return TicketMedio;
	}

	public void setTicketMedio() {
		TicketMedio = (this.vlMinhaVendas / this.QtdeVendas);
	}

	public Double getVlTotalDesconto() {
		return vlTotalDesconto;
	}

	public void setVlTotalDesconto(Double vlTotalDesconto) {
		this.vlTotalDesconto = vlTotalDesconto;
	}

	public Double getVlTotalAcrescimo() {
		return vlTotalAcrescimo;
	}

	public void setVlTotalAcrescimo(Double vlTotalAcrescimo) {
		this.vlTotalAcrescimo = vlTotalAcrescimo;
	}

	public Double getTempQtdeVendas() {
		return tempQtdeVendas;
	}

	public void setTempQtdeVendas(Double tempQtdeVendas) {
		this.tempQtdeVendas = tempQtdeVendas;
	}

	public Double getVlVendasCanceladas() {
		return vlVendasCanceladas;
	}

	public void setVlVendasCanceladas(Double vlVendasCanceladas) {
		this.vlVendasCanceladas = vlVendasCanceladas;
	}

	public Double getQtdeVendasCanceladas() {
		return QtdeVendasCanceladas;
	}

	public void setQtdeVendasCanceladas(Double qtdeVendasCanceladas) {
		QtdeVendasCanceladas = qtdeVendasCanceladas;
	}

	public Double getQtdeProdutosVendidos() {
		return QtdeProdutosVendidos;
	}

	public void setQtdeProdutosVendidos(Double qtdeProdutosVendidos) {
		QtdeProdutosVendidos = qtdeProdutosVendidos;
	}

	public Double getPA() {
		return PA;
	}

	public void setPA() {
		PA = (this.QtdeProdutosVendidos / this.tempQtdeVendas);
	}
}
