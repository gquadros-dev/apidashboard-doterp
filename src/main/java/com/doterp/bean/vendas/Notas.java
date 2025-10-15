package com.doterp.bean.vendas;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Set;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

@Entity
@Table(name = "notas")
public class Notas implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "codigo")
    private Integer codigo;
  
    @Column(name = "chave")
    private String chave;
    
    @Column(name = "total_vnf")
    private BigDecimal total_vnf;
    
    @Column(name = "total_vdesc")
    private BigDecimal total_vdesc;
    
    @Column(name = "total_voutro")
    private BigDecimal total_voutro;    
    
  
    @OneToMany(fetch = FetchType.EAGER, mappedBy = "notas", cascade = CascadeType.ALL, orphanRemoval = true)
	private Set<NotasItens> listaNotasItens;
    
    
    public Notas() {
    }


	public Integer getCodigo() {
		return codigo;
	}


	public void setCodigo(Integer codigo) {
		this.codigo = codigo;
	}


	public String getChave() {
		return chave;
	}


	public Set<NotasItens> getListaNotasItens() {
		return listaNotasItens;
	}


	public void setListaNotasItens(Set<NotasItens> listaNotasItens) {
		this.listaNotasItens = listaNotasItens;
	}


	public void setChave(String chave) {
		this.chave = chave;
	}


	public BigDecimal getTotal_vnf() {
		return total_vnf;
	}


	public void setTotal_vnf(BigDecimal total_vnf) {
		this.total_vnf = total_vnf;
	}


	public BigDecimal getTotal_vdesc() {
		return total_vdesc;
	}


	public void setTotal_vdesc(BigDecimal total_vdesc) {
		this.total_vdesc = total_vdesc;
	}


	public BigDecimal getTotal_voutro() {
		return total_voutro;
	}


	public void setTotal_voutro(BigDecimal total_voutro) {
		this.total_voutro = total_voutro;
	}


	@Override
	public String toString() {
		return "Notas [codigo=" + codigo + ", chave=" + chave + ", total_vnf=" + total_vnf + ", total_vdesc="
				+ total_vdesc + ", total_voutro=" + total_voutro + ", listaNotasItens=" + listaNotasItens + "]";
	}
	
}
