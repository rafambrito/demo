package com.example.demo.domain.service.model;

public class Cotacao {
	private final Integer codigoProduto;
    private final String nomeProduto;
    private final String regraAplicada;

    public Cotacao(String nomeProduto, Integer codigoProduto, String regraAplicada) {
    	this.codigoProduto = codigoProduto;
        this.nomeProduto = nomeProduto;
        this.regraAplicada = regraAplicada;
    }

	public Integer getCodigoProduto() {
		return codigoProduto;
	}

	public String getNomeProduto() {
		return nomeProduto;
	}

	public String getRegraAplicada() {
		return regraAplicada;
	}


}
