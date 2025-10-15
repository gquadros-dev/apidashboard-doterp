package com.doterp.bean.dashboard;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;


@Entity
public class Dados_1 implements Serializable {
	private static final long serialVersionUID = 1L;
	
	@Id
	public int Codigo;
	
	@Column(name = "TotalVendas")
	public Double TotalVendas;
	
	@Column(name = "NumerodeVendas")
	public Double NumerodeVendas;
	
	@Column(name = "TotalDesconto")
	public Double TotalDesconto;
	
	@Column(name = "TotalAcrescimo")
	public Double TotalAcrescimo;

	@Column(name = "QtdeProdutosVendidos")
	public Double QtdeProdutosVendidos;
	
}
