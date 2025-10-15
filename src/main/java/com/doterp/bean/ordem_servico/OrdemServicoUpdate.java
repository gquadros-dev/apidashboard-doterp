package com.doterp.bean.ordem_servico;

import java.util.Date;


public class OrdemServicoUpdate {


    private Integer codigo;
    private String dataHoraEmissao; 
    private String dataHoraFechamento; 
    private String observacoes;
    private String email;
    private String telefone;

    public OrdemServicoUpdate() {
    }



	public String getEmail() {
		return email;
	}



	public void setEmail(String email) {
		this.email = email;
	}



	public String getTelefone() {
		return telefone;
	}



	public Integer getCodigo() {
		return codigo;
	}



	public void setCodigo(Integer codigo) {
		this.codigo = codigo;
	}


	public String getDataHoraEmissao() {
		return dataHoraEmissao;
	}



	public void setDataHoraEmissao(String dataHoraEmissao) {
		this.dataHoraEmissao = dataHoraEmissao;
	}



	public String getDataHoraFechamento() {
		return dataHoraFechamento;
	}



	public void setDataHoraFechamento(String dataHoraFechamento) {
		this.dataHoraFechamento = dataHoraFechamento;
	}



	public String getObservacoes() {
		return observacoes;
	}



	public void setObservacoes(String observacoes) {
		this.observacoes = observacoes;
	}

	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}



	
}
