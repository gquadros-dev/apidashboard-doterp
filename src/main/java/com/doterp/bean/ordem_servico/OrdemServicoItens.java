package com.doterp.bean.ordem_servico;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
@Table(name = "ordem_servico_itens")
public class OrdemServicoItens implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "codigo")
    private Integer codigo;
  
    @Column(name = "codigo_empresa")
    private Integer codigoEmpresa;
    
    @Column(name = "cprod")
    private Integer cprod; 
    
    @Column(name = "xprod")
    private String xprod;  
    
    @Column(name = "infadprod")
    private String infadprod;
    
    @Column(name = "ucom")
    private String ucom;
    
    @Column(name = "qcom")
    private BigDecimal qcom; 
    
    @Column(name = "vuncom")
    private BigDecimal vuncom; 
    
    @Column(name = "vprod")
    private BigDecimal vprod;

    @Column(name = "vdesc")
    private BigDecimal vdesc;

    @Column(name = "codigo_grade")
    private Integer codigoGrade;
    
    @JsonBackReference
	@JoinColumn(name = "codigo_os", referencedColumnName = "codigo")
	 @OneToOne(optional = false)
	 private OrdemServico ordemServico;
    
    
    public OrdemServicoItens() {
    }


	public Integer getCodigo() {
		return codigo;
	}


	public void setCodigo(Integer codigo) {
		this.codigo = codigo;
	}


	public Integer getCodigoEmpresa() {
		return codigoEmpresa;
	}


	public void setCodigoEmpresa(Integer codigoEmpresa) {
		this.codigoEmpresa = codigoEmpresa;
	}


	public Integer getCprod() {
		return cprod;
	}


	public void setCprod(Integer cprod) {
		this.cprod = cprod;
	}


	public String getXprod() {
		return xprod;
	}


	public void setXprod(String xprod) {
		this.xprod = xprod;
	}


	public String getInfadprod() {
		return infadprod;
	}


	public void setInfadprod(String infadprod) {
		this.infadprod = infadprod;
	}


	public String getUcom() {
		return ucom;
	}


	public void setUcom(String ucom) {
		this.ucom = ucom;
	}


	public BigDecimal getQcom() {
		return qcom;
	}


	public void setQcom(BigDecimal qcom) {
		this.qcom = qcom;
	}


	public BigDecimal getVuncom() {
		return vuncom;
	}


	public void setVuncom(BigDecimal vuncom) {
		this.vuncom = vuncom;
	}


	public BigDecimal getVprod() {
		return vprod;
	}


	public void setVprod(BigDecimal vprod) {
		this.vprod = vprod;
	}


	public BigDecimal getVdesc() {
		return vdesc;
	}


	public void setVdesc(BigDecimal vdesc) {
		this.vdesc = vdesc;
	}


	public Integer getCodigoGrade() {
		return codigoGrade;
	}


	public void setCodigoGrade(Integer codigoGrade) {
		this.codigoGrade = codigoGrade;
	}


	public OrdemServico getOrdemServico() {
		return ordemServico;
	}


	public void setOrdemServico(OrdemServico ordemServico) {
		this.ordemServico = ordemServico;
	}

}
