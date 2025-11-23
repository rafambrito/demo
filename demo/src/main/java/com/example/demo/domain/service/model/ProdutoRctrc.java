package com.example.demo.domain.service.model;

public class ProdutoRctrc extends Produto {
    private static final long serialVersionUID = 1L;
    
	public ProdutoRctrc() { 
    	super(10002, "RCTR-C", 540, "N", true, 1); 
    }
	
    @Override
    public String getTipo() { 
    	return String.valueOf(this.getCodigo());    	
    }
    
}
