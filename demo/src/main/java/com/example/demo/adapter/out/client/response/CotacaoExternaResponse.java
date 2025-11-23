package com.example.demo.adapter.out.client.response;

public class CotacaoExternaResponse {
	private Integer codProduto;
    private String nomeProduto;
    private Integer codRamo;
    private String tipoViagem;
    private Boolean isRnpa; 
    private Integer ramoRNPA;
    private Long idCliente;
    private Double valorBase; 
    private String codProdutoVinculado;
    
    public CotacaoExternaResponse(){
    	super();
    }
    
	public Integer getCodProduto() {
		return codProduto;
	}
	public void setCodProduto(Integer codProduto) {
		this.codProduto = codProduto;
	}
	public String getNomeProduto() {
		return nomeProduto;
	}
	public void setNomeProduto(String nomeProduto) {
		this.nomeProduto = nomeProduto;
	}
	public Integer getCodRamo() {
		return codRamo;
	}
	public void setCodRamo(Integer codRamo) {
		this.codRamo = codRamo;
	}
	public String getTipoViagem() {
		return tipoViagem;
	}
	public void setTipoViagem(String tipoViagem) {
		this.tipoViagem = tipoViagem;
	}
	public Boolean getIsRnpa() {
		return isRnpa;
	}
	public void setIsRnpa(Boolean isRnpa) {
		this.isRnpa = isRnpa;
	}
	public Integer getRamoRNPA() {
		return ramoRNPA;
	}
	public void setRamoRNPA(Integer ramoRNPA) {
		this.ramoRNPA = ramoRNPA;
	}
	public Long getIdCliente() {
		return idCliente;
	}
	public void setIdCliente(Long idCliente) {
		this.idCliente = idCliente;
	}
	public Double getValorBase() {
		return valorBase;
	}
	public void setValorBase(Double valorBase) {
		this.valorBase = valorBase;
	}
	public String getCodProdutoVinculado() {
		return codProdutoVinculado;
	}
	public void setCodProdutoVinculado(String codProdutoVinculado) {
		this.codProdutoVinculado = codProdutoVinculado;
	} 
}
