package com.example.demo.ports.out;

import com.example.demo.domain.service.model.Produto;

public interface RegraCotacaoPort {
	// A chave usada para identificar esta regra no Map (Strategy Pattern)
	String getTipoRegra(); 
    void aplicarRegra(Produto produto);
    
    /**
     * Indica se esta regra de cotação requer checagem de duplicidade.
     * O valor padrão é false (a checagem é ignorada).
     */
    default boolean requerChecagemDuplicidade() {
        return false;
    }
    
    default String requerCotacaoPreviaProduto() {
        return ""; // Padrão: Não requer cotação prévia
    }
}
