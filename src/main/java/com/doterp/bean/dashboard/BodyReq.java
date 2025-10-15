package com.doterp.bean.dashboard;

import java.util.Date;
import java.util.TimeZone;

public class BodyReq {
	public Date dataInicial;
	public Date dataFinal;
	public Integer codigoUsuario;
	public Integer codigoEmpresa;
	
	public BodyReq() {
		TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
	}

	public BodyReq(Date dataInicial, Date dataFinal, Integer codUser, Integer codEmpre) {
		this.dataInicial = dataInicial;
		this.dataFinal = dataFinal;
		this.codigoUsuario = codUser;
		this.codigoEmpresa = codEmpre;
	}

	public Date getDataInicial() {
		return dataInicial;
	}

	public void setDataInicial(Date dataInicial) {
		this.dataInicial = dataInicial;
	}

	public Date getDataFinal() {
		return dataFinal;
	}

	public void setDataFinal(Date dataFinal) {
		this.dataFinal = dataFinal;
	}

	public Integer getCodUser() {
		return codigoUsuario;
	}

	public void setCodUser(Integer codUser) {
		this.codigoUsuario = codUser;
	}

	public Integer getCodEmpre() {
		return codigoEmpresa;
	}

	public void setCodEmpre(Integer codEmpre) {
		this.codigoEmpresa = codEmpre;
	}

	@Override
	public String toString() {
		return "TopDezBody [dataInicial=" + dataInicial + ", dataFinal=" + dataFinal + ", codigoUsuario=" + codigoUsuario
				+ ", codigoEmpresa=" + codigoEmpresa + "]";
	}
}
