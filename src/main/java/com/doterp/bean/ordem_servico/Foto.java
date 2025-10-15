package com.doterp.bean.ordem_servico;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "ordem_servico_foto")
public class Foto implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "codigo")
    private Integer codigo;
  
    @Column(name = "foto")
    private String foto;
    
    @Column(name = "codigo_os")
    private Integer codigoOs; 
    @Column(name = "tipo")
    private String tipo;
    @Column(name = "codigo_movel")
    private String codigoMovel;
    
    
    
    public Foto() {
    }


	public String getCodigoMovel() {
		return codigoMovel;
	}


	public void setCodigoMovel(String codigoMovel) {
		this.codigoMovel = codigoMovel;
	}


	public String getTipo() {
		return tipo;
	}


	public void setTipo(String tipo) {
		this.tipo = tipo;
	}


	public Integer getCodigo() {
		return codigo;
	}


	public void setCodigo(Integer codigo) {
		this.codigo = codigo;
	}


	public String getFoto() {
		return foto;
	}


	public void setFoto(String foto) {
		this.foto = foto;
	}


	public Integer getCodigoOs() {
		return codigoOs;
	}


	public void setCodigoOs(Integer codigoOs) {
		this.codigoOs = codigoOs;
	}


	
}
