package com.example.demo.domain.service.assembler;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.example.demo.domain.service.model.Cotacao;
import com.example.demo.domain.service.model.ItemCotacao;
import com.example.demo.domain.service.model.Produto;

@Component
public class CotacaoAssembler {

    public List<Object> montarComplementos(Cotacao cotacao, Produto produto) {

        List<Object> complementos = new ArrayList<>();

        // exemplo: criar item automaticamente
        ItemCotacao item = new ItemCotacao();
        
        complementos.add(item);

        return complementos;
    }
}