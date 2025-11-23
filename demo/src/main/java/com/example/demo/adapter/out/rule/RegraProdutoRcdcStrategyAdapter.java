package com.example.demo.adapter.out.rule;

import org.springframework.stereotype.Component;

import com.example.demo.domain.service.model.Produto;
import com.example.demo.ports.out.RegraCotacaoPort;

@Component("10003") // O nome do Bean DEVE ser o tipo do produto
public class RegraProdutoRcdcStrategyAdapter implements RegraCotacaoPort {
    @Override
    public String getTipoRegra() {
        return "10003"; // Chave para o Map
    }
    
    @Override
    public void aplicarRegra(Produto produto) {
    	System.out.println("Aplicando strategy para o RC-DC");
    }
    
    @Override
    public boolean requerChecagemDuplicidade() {
        return true; // Liga a checagem, sobrescrevendo o default
    }
    
    @Override
    public String requerCotacaoPreviaProduto() {
        return "10002"; // Requer o código do Produto A
    }
}