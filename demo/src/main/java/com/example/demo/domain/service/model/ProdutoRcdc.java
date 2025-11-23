package com.example.demo.domain.service.model;

public class ProdutoRcdc extends Produto {
    private static final long serialVersionUID = 1L;

	public ProdutoRcdc() { 
    	super(10003, "RC-DC", 550, "N", true, 2);
    }
    
    @Override
    public String getTipo() {
    	return String.valueOf(this.getCodigo());
    }

}