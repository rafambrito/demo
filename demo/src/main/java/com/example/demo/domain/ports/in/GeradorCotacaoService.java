package com.example.demo.domain.ports.in;

import com.example.demo.domain.service.model.Cotacao;
import com.example.demo.domain.service.model.Produto;

public interface GeradorCotacaoService {
	Cotacao gerarCotacao(Produto produto);
	Cotacao gerarCotacaoByToken(String token);
}
