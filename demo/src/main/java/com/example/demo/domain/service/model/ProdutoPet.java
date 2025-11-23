package com.example.demo.domain.service.model;

public class ProdutoPet extends Produto {

	private static final long serialVersionUID = 1L;

	public ProdutoPet() { 
    	super(10009, "Pequeno Transportador", 540, "N", true, 1);
    }
    
	@Override
	public String getTipo() {
		return String.valueOf(this.getCodigo());
	}

}
