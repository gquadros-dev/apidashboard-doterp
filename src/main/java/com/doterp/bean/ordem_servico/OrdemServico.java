package com.doterp.bean.ordem_servico;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.Set;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity
@Table(name = "ordem_servico")
public class OrdemServico implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "codigo")
    private Integer codigo;
  
    @Column(name = "codigo_empresa")
    private Integer codigoEmpresa;
    
    @Column(name = "codigo_vendedor")
    private Integer codigoVendedor; 
    
    @Column(name = "data_hora_emissao")
    private Date dataHoraEmissao; 
    
    @Column(name = "data_hora_fechamento")
    private Date dataHoraFechamento; 
    
    @Column(name = "solicitante")
    private String solicitante;
    
    @Column(name = "descricao_item_conserto")
    private String descricaoItemConserto;
    
    @Column(name = "servico_afazer")
    private String servicoAfazer;
    
    @Column(name = "valor_produtos")
    private BigDecimal valorProdutos; 
    
    @Column(name = "valor_servicos")
    private BigDecimal valorServicos; 
    
    @Column(name = "valor_total")
    private BigDecimal valortotal; 
    
    @Column(name = "observacoes")
    private String observacoes;
    
    @Column(name = "status")
    private Integer status; 

    @Column(name = "peso_liquido")
    private BigDecimal pesoLiquido;

    @Column(name = "peso_bruto")
    private BigDecimal pesoBruto;
    
    @Column(name = "qtde_volume")
    private BigDecimal qtdeVolume;    
    
    @Column(name = "comp1")
    private String comp1;
    
    @Column(name = "comp2")
    private String comp2;
    
    @Column(name = "comp3")
    private String comp3;
    
    @Column(name = "comp4")
    private String comp4;
    
    @Column(name = "valor_desconto")
    private BigDecimal valorDesconto;  
    
    @Column(name = "historico_agrupamento")
    private String historicoAgrupamento;
    
    @Column(name = "email")
    private String email;
    
    @Column(name = "telefone")
    private String telefone;
    
	@JoinColumn(name = "codigo_cliente", referencedColumnName = "codigo")
	 @OneToOne(optional = false)
	 private Pessoa pessoa;
	
	@JsonManagedReference
    @OneToMany(fetch = FetchType.EAGER, mappedBy = "ordemServico", cascade = CascadeType.ALL, orphanRemoval = true)
	private Set<OrdemServicoItens> listaOrdemServicoItens;
    
    
    public OrdemServico() {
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



	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}



	public Set<OrdemServicoItens> getListaOrdemServicoItens() {
		return listaOrdemServicoItens;
	}



	public void setListaOrdemServicoItens(Set<OrdemServicoItens> listaOrdemServicoItens) {
		this.listaOrdemServicoItens = listaOrdemServicoItens;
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


	public Pessoa getPessoa() {
		return pessoa;
	}



	public void setPessoa(Pessoa pessoa) {
		this.pessoa = pessoa;
	}



	public Integer getCodigoVendedor() {
		return codigoVendedor;
	}



	public void setCodigoVendedor(Integer codigoVendedor) {
		this.codigoVendedor = codigoVendedor;
	}



	public Date getDataHoraEmissao() {
		return dataHoraEmissao;
	}



	public void setDataHoraEmissao(Date dataHoraEmissao) {
		this.dataHoraEmissao = dataHoraEmissao;
	}



	public Date getDataHoraFechamento() {
		return dataHoraFechamento;
	}



	public void setDataHoraFechamento(Date dataHoraFechamento) {
		this.dataHoraFechamento = dataHoraFechamento;
	}



	public String getSolicitante() {
		return solicitante;
	}



	public void setSolicitante(String solicitante) {
		this.solicitante = solicitante;
	}



	public String getDescricaoItemConserto() {
		return descricaoItemConserto;
	}



	public void setDescricaoItemConserto(String descricaoItemConserto) {
		this.descricaoItemConserto = descricaoItemConserto;
	}



	public String getServicoAfazer() {
		return servicoAfazer;
	}



	public void setServicoAfazer(String servicoAfazer) {
		this.servicoAfazer = servicoAfazer;
	}



	public BigDecimal getValorProdutos() {
		return valorProdutos;
	}



	public void setValorProdutos(BigDecimal valorProdutos) {
		this.valorProdutos = valorProdutos;
	}



	public BigDecimal getValorServicos() {
		return valorServicos;
	}



	public void setValorServicos(BigDecimal valorServicos) {
		this.valorServicos = valorServicos;
	}



	public BigDecimal getValortotal() {
		return valortotal;
	}



	public void setValortotal(BigDecimal valortotal) {
		this.valortotal = valortotal;
	}



	public String getObservacoes() {
		return observacoes;
	}



	public void setObservacoes(String observacoes) {
		this.observacoes = observacoes;
	}



	public Integer getStatus() {
		return status;
	}



	public void setStatus(Integer status) {
		this.status = status;
	}



	public BigDecimal getPesoLiquido() {
		return pesoLiquido;
	}



	public void setPesoLiquido(BigDecimal pesoLiquido) {
		this.pesoLiquido = pesoLiquido;
	}



	public BigDecimal getPesoBruto() {
		return pesoBruto;
	}



	public void setPesoBruto(BigDecimal pesoBruto) {
		this.pesoBruto = pesoBruto;
	}



	public BigDecimal getQtdeVolume() {
		return qtdeVolume;
	}



	public void setQtdeVolume(BigDecimal qtdeVolume) {
		this.qtdeVolume = qtdeVolume;
	}



	public String getComp1() {
		return comp1;
	}



	public void setComp1(String comp1) {
		this.comp1 = comp1;
	}



	public String getComp2() {
		return comp2;
	}



	public void setComp2(String comp2) {
		this.comp2 = comp2;
	}



	public String getComp3() {
		return comp3;
	}



	public void setComp3(String comp3) {
		this.comp3 = comp3;
	}



	public String getComp4() {
		return comp4;
	}



	public void setComp4(String comp4) {
		this.comp4 = comp4;
	}



	public BigDecimal getValorDesconto() {
		return valorDesconto;
	}



	public void setValorDesconto(BigDecimal valorDesconto) {
		this.valorDesconto = valorDesconto;
	}



	public String getHistoricoAgrupamento() {
		return historicoAgrupamento;
	}



	public void setHistoricoAgrupamento(String historicoAgrupamento) {
		this.historicoAgrupamento = historicoAgrupamento;
	}
	
}
