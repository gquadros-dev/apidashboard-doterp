package com.doterp.bean.database;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "locatario")
public class Locatario implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;
    private String url;
    @Column(name = "nome_base")
    private String nomeBase;
    @Column(name = "user_base")
    private String userBase;
    @Column(name = "senha_base")
    private String senhaBase;
    @Column(name = "driver_class")
    private String driverClass;
    private String ativo;
    @Column(name = "serial_ativacao_retaguarda")
    private String serialAtivacaoRetaguarda;
    
	
    public Locatario() {
    }

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public String getUserBase() {
		return userBase;
	}

	public void setUserBase(String userBase) {
		this.userBase = userBase;
	}

	public String getSenhaBase() {
		return senhaBase;
	}

	public void setSenhaBase(String senhaBase) {
		this.senhaBase = senhaBase;
	}

	public String getDriverClass() {
		return driverClass;
	}

	public void setDriverClass(String driverClass) {
		this.driverClass = driverClass;
	}

	public String getNomeBase() {
		return nomeBase;
	}

	public void setNomeBase(String nomeBase) {
		this.nomeBase = nomeBase;
	}

	public String getAtivo() {
		return ativo;
	}

	public void setAtivo(String ativo) {
		this.ativo = ativo;
	}

	public String getSerialAtivacaoRetaguarda() {
		return serialAtivacaoRetaguarda;
	}

	public void setSerialAtivacaoRetaguarda(String serialAtivacaoRetaguarda) {
		this.serialAtivacaoRetaguarda = serialAtivacaoRetaguarda;
	}
}
