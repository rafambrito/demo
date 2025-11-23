package com.example.demo.adapter.out.rule;

import org.springframework.stereotype.Component;

import com.example.demo.domain.service.model.Produto;
import com.example.demo.ports.out.RegraCotacaoPort;

@Component("10009") 
public class RegraProdutoPetStrategyAdapter implements RegraCotacaoPort {
    @Override
    public String getTipoRegra() {
        return "10009";
    }
    
    @Override
    public void aplicarRegra(Produto produto) {
    	System.out.println("Aplicando strategy para o PET");
    }
}
