package com.example.demo.adapter.out.rule;

import org.springframework.stereotype.Component;

import com.example.demo.domain.service.model.Produto;
import com.example.demo.ports.out.RegraCotacaoPort;

@Component("10002") // O nome do Bean DEVE ser o tipo do produto para ser injetado no Map
public class RegraProdutoRctrcStrategyAdapter implements RegraCotacaoPort {
    @Override
    public String getTipoRegra() {
        return "10002"; // Chave para o Map
    }
    
    @Override
    public void aplicarRegra(Produto produto) {
    	System.out.println("Aplicando strategy para o RCTR-C");
    }
    
    @Override
    public boolean requerChecagemDuplicidade() {
        return true; // Liga a checagem, sobrescrevendo o default
    }
}