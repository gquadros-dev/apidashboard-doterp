package com.doterp.bean.vendas;

import javax.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;

@Entity
@Table(name = "notas_itens")
public class NotasItens implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "codigo")
    private Integer codigo;
	
	@JoinColumn(name = "codigo_nota", referencedColumnName = "codigo")
	 @OneToOne(optional = false)
	 private Notas notas;
  
    @Column(name = "cprod")
    private Integer cprod;

    @Column(name = "xprod")
    private String xprod;
 
    @Column(name = "qcom")
    private BigDecimal qcom;
    
    @Column(name = "vuncom")
    private BigDecimal vuncom;
    
    @Column(name = "vprod")
    private BigDecimal vprod;
    
    @Column(name = "vfrete")
    private BigDecimal vfrete;
    
    @Column(name = "vseg")
    private BigDecimal vseg;
    
    @Column(name = "vdesc")
    private BigDecimal vdesc;
    
    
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


	public BigDecimal getVfrete() {
		return vfrete;
	}


	public void setVfrete(BigDecimal vfrete) {
		this.vfrete = vfrete;
	}


	public BigDecimal getVseg() {
		return vseg;
	}


	public void setVseg(BigDecimal vseg) {
		this.vseg = vseg;
	}


	public BigDecimal getVdesc() {
		return vdesc;
	}


	public void setVdesc(BigDecimal vdesc) {
		this.vdesc = vdesc;
	}


	public NotasItens() {
    }


	public Integer getCodigo() {
		return codigo;
	}


	public void setCodigo(Integer codigo) {
		this.codigo = codigo;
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


	public BigDecimal getQcom() {
		return qcom;
	}


	public void setQcom(BigDecimal qcom) {
		this.qcom = qcom;
	}





}
