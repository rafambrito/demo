package com.example.demo.domain.service.model;

import java.io.Serializable;

public abstract class Produto implements Serializable{
    private static final long serialVersionUID = 1L;
	private Integer codigo;
	private String nome;
	private Integer ramo;
	private String tipoViagem;
	private boolean isRNPA;
	private Integer ramoRNPA;
	private Long clientId;
	
	public Produto() {
		super();
	}
	
	public Produto(Integer codigo, String nome, Integer ramo, String tipoViagem, boolean isRNPA, Integer ramoRNPA) {
		super();
		this.codigo = codigo;
		this.nome = nome;
		this.ramo = ramo;
		this.tipoViagem = tipoViagem;
		this.isRNPA = isRNPA;
		this.ramoRNPA = ramoRNPA;
	}
	
	public Integer getCodigo() {
		return codigo;
	}


	public void setCodigo(Integer codigo) {
		this.codigo = codigo;
	}


	public String getNome() {
		return nome;
	}


	public void setNome(String nome) {
		this.nome = nome;
	}


	public Integer getRamo() {
		return ramo;
	}


	public void setRamo(Integer ramo) {
		this.ramo = ramo;
	}


	public String getTipoViagem() {
		return tipoViagem;
	}


	public void setTipoViagem(String tipoViagem) {
		this.tipoViagem = tipoViagem;
	}


	public boolean isRNPA() {
		return isRNPA;
	}


	public void setRNPA(boolean isRNPA) {
		this.isRNPA = isRNPA;
	}


	public Integer getRamoRNPA() {
		return ramoRNPA;
	}


	public void setRamoRNPA(Integer ramoRNPA) {
		this.ramoRNPA = ramoRNPA;
	}

	public Long getClientId() {
		return clientId;
	}

	public void setClientId(Long clientId) {
		this.clientId = clientId;
	}
    // Método abstrato para identificar o tipo de regra
    public abstract String getTipo();

}
