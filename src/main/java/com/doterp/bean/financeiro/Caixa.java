package com.doterp.bean.financeiro;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "caixa")
public class Caixa implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "codigo")
    private Integer codigo;
  
    @Column(name = "descricao")
    private String descricao;
    
    
    @Column(name = "data_movimento")
    private Date data_movimento; 
    
    @Column(name = "valor")
    private BigDecimal valor;  
    
    
    @Column(name = "codigo_usuario")
    private Integer codigo_usuario; 
    
    @Column(name = "codigo_empresa")
    private Integer codigo_empresa; 
    
    @Column(name = "tipo")
    private String tipo;
    
    public Caixa() {
    }

	public Integer getCodigo() {
		return codigo;
	}

	public void setCodigo(Integer codigo) {
		this.codigo = codigo;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public Date getData_movimento() {
		return data_movimento;
	}

	public void setData_movimento(Date data_movimento) {
		this.data_movimento = data_movimento;
	}

	public BigDecimal getValor() {
		return valor;
	}

	public void setValor(BigDecimal valor) {
		this.valor = valor;
	}

	public Integer getCodigo_usuario() {
		return codigo_usuario;
	}

	public void setCodigo_usuario(Integer codigo_usuario) {
		this.codigo_usuario = codigo_usuario;
	}

	public Integer getCodigo_empresa() {
		return codigo_empresa;
	}

	public void setCodigo_empresa(Integer codigo_empresa) {
		this.codigo_empresa = codigo_empresa;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	
}
