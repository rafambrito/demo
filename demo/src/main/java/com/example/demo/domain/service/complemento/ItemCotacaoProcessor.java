package com.example.demo.domain.service.complemento;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.example.demo.domain.ports.out.ItemCotacaoRepositoryPort;
import com.example.demo.domain.service.model.Cotacao;
import com.example.demo.domain.service.model.ItemCotacao;

@Component
public class ItemCotacaoProcessor implements ComplementoProcessor {

    private final ItemCotacaoRepositoryPort repository;

    public ItemCotacaoProcessor(ItemCotacaoRepositoryPort repository) {
        this.repository = repository;
    }

    @Override
    public void processar(Cotacao cotacao, List<Object> complementos) {

        List<ItemCotacao> itens = complementos.stream()
                .filter(ItemCotacao.class::isInstance)
                .map(ItemCotacao.class::cast)
                .peek(i -> {
                    //if (i.getCotacaoId() == null) {
                    //    i.setCotacaoId(cotacao.getId());
                    //}
                })
                .collect(Collectors.toList());

        if (!itens.isEmpty()) {
            repository.salvarItens(itens);
        }
    }
}