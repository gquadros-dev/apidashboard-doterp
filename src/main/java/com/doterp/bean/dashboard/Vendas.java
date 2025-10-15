package com.doterp.bean.dashboard;

import java.io.Serializable;
import java.util.Objects;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "notas")
public class Vendas implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id	
	@Column(name = "Data")
	private String data;

	@Column(name = "Valor")
	private Double valor;

	public Vendas(String data, Double valor) {
		super();
		this.data = data;
		this.valor = valor;
	}
	
	public Vendas() {
	}
	
	public String getData() {
		return data;
	}

	public void setData(String data) {
		this.data = data;
	}

	public Double getValor() {
		return valor;
	}

	public void setValor(Double valor) {
		this.valor = valor;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	@Override
	public int hashCode() {
		return Objects.hash(data, valor);
	}

	@Override
	public String toString() {
		return "Vendas [data=" + data + ", valor=" + valor + "]";
	}	
}
