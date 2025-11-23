package com.example.demo.domain.ports.out;

import java.util.List;

import com.example.demo.domain.service.model.ItemCotacao;

public interface ItemCotacaoRepositoryPort {
	 List<ItemCotacao> salvarItens(List<ItemCotacao> itens);
}
