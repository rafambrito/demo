package com.example.demo.adapter.out.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.demo.domain.ports.out.ItemCotacaoRepositoryPort;
import com.example.demo.domain.service.model.ItemCotacao;

@Repository
public class ItemCotacaoRepositoryAdapter implements ItemCotacaoRepositoryPort {

    //private final ItemCotacaoJpaRepository jpa;

    //public ItemCotacaoRepositoryAdapter(ItemCotacaoJpaRepository jpa) {
     //   this.jpa = jpa;
    //}

    @Override
    //@Transactional
    public List<ItemCotacao> salvarItens(List<ItemCotacao> itens) {
    	/*
        List<ItemCotacaoEntity> entities = itens.stream()
                .map(this::toEntity)
                .collect(Collectors.toList());

        List<ItemCotacaoEntity> saved = jpa.saveAll(entities);

        return saved.stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
        */
    	return null;
    }
    
    /*
    private ItemCotacaoEntity toEntity(ItemCotacao i) {
        ItemCotacaoEntity e = new ItemCotacaoEntity();
        e.setId(i.getId());
        e.setCotacaoId(i.getCotacaoId());
        e.setCodigo(i.getCodigo());
        e.setDescricao(i.getDescricao());
        e.setValor(i.getValor());
        e.setQuantidade(i.getQuantidade());
        return e;
    }

    private ItemCotacao toDomain(ItemCotacaoEntity e) {
        ItemCotacao item = new ItemCotacao(
                e.getCotacaoId(),
                e.getCodigo(),
                e.getDescricao(),
                e.getValor(),
                e.getQuantidade()
        );
        item.setId(e.getId());
        return item;
    }
    */
}
