package com.example.demo.adapter.out.builder;

import java.util.ArrayList;
import java.util.List;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import com.example.demo.domain.service.model.Cotacao;
import com.example.demo.domain.service.model.ItemCotacao;
import com.example.demo.domain.service.model.Produto;
import com.example.demo.ports.out.CotacaoComplementoBuilderPort;

@Component
@Order(100)
public class ItemCotacaoBuilder implements CotacaoComplementoBuilderPort {

    @Override
    public boolean suporta(Produto produto) {
        return true;
    }

    @Override
    public List<Object> montar(Cotacao cotacao, Produto produto) {

        List<Object> itens = new ArrayList<>();

        ItemCotacao base = new ItemCotacao();

        itens.add(base);
        return itens;
    }

}
