package com.doterp.bean.dashboard;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class ResumoCaixa implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "codigo")
	private Integer codigo;
	
	@Column(name = "fantasia")
	private String fantasia;
	
	@Column(name = "login")
	private String login;

	@Column(name = "codigo_usuario")
	private Integer codigoUsuario;

	@Column(name = "codigo_empresa")
	private Integer codigoEmpresa;

	@Column(name = "abertura")
	private Double abertura;

	@Column(name = "entrada")
	private Double entrada;

	@Column(name = "saida")
	private Double saida;

	@Column(name = "total")
	private Double total;

	@Column(name = "fechamento")
	private Double fechamento;

	@Column(name = "diferenca")
	private Double diferenca;
	
	public ResumoCaixa() {
	}

	public Integer getCodigo() {
		return codigo;
	}

	public void setCodigo(Integer codigo) {
		this.codigo = codigo;
	}

	public String getFantasia() {
		return fantasia;
	}

	public void setFantasia(String fantasia) {
		this.fantasia = fantasia;
	}

	public String getLogin() {
		return login;
	}

	public void setLogin(String login) {
		this.login = login;
	}

	public Integer getCodigoUsuario() {
		return codigoUsuario;
	}

	public void setCodigoUsuario(Integer codigoUsuario) {
		this.codigoUsuario = codigoUsuario;
	}

	public Integer getCodigoEmpresa() {
		return codigoEmpresa;
	}

	public void setCodigoEmpresa(Integer codigoEmpresa) {
		this.codigoEmpresa = codigoEmpresa;
	}

	public Double getAbertura() {
		return abertura;
	}

	public void setAbertura(Double abertura) {
		this.abertura = abertura;
	}

	public Double getEntrada() {
		return entrada;
	}

	public void setEntrada(Double entrada) {
		this.entrada = entrada;
	}

	public Double getSaida() {
		return saida;
	}

	public void setSaida(Double saida) {
		this.saida = saida;
	}

	public Double getTotal() {
		return total;
	}

	public void setTotal(Double total) {
		this.total = total;
	}

	public Double getFechamento() {
		return fechamento;
	}

	public void setFechamento(Double fechamento) {
		this.fechamento = fechamento;
	}

	public Double getDiferenca() {
		return diferenca;
	}

	public void setDiferenca(Double diferenca) {
		this.diferenca = diferenca;
	}

	@Override
	public String toString() {
		return "ResumoCaixa [codigo=" + codigo + ", fantasia=" + fantasia + ", login=" + login + ", codigoUsuario="
				+ codigoUsuario + ", codigoEmpresa=" + codigoEmpresa + ", abertura=" + abertura + ", entrada=" + entrada
				+ ", saida=" + saida + ", total=" + total + ", fechamento=" + fechamento + ", diferenca=" + diferenca
				+ "]";
	}
}
