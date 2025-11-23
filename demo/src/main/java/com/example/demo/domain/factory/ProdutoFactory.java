package com.example.demo.domain.factory;

import org.springframework.stereotype.Component;

import com.example.demo.domain.exceptions.ProdutoNaoEncontradoException;
import com.example.demo.domain.service.model.Produto;
import com.example.demo.domain.service.model.ProdutoPet;
import com.example.demo.domain.service.model.ProdutoRcdc;
import com.example.demo.domain.service.model.ProdutoRctrc;

@Component
public class ProdutoFactory {
public Produto criarProduto(Integer codigoProduto) {
        
        if (codigoProduto == null) {
             throw new IllegalArgumentException("Código do produto não pode ser nulo.");
        }
        
        switch (codigoProduto) {
            case 10002:
                return new ProdutoRctrc();
            case 10003:
                return new ProdutoRcdc();
            case 10009:
                return new ProdutoPet();
            default:
                throw new ProdutoNaoEncontradoException("Tipo de produto desconhecido: " + codigoProduto);
        }
    }
}
