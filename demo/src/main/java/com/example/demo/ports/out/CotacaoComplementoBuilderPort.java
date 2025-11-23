package com.example.demo.ports.out;

import java.util.List;

import com.example.demo.domain.service.model.Cotacao;
import com.example.demo.domain.service.model.Produto;

public interface CotacaoComplementoBuilderPort {
	 boolean suporta(Produto produto);

	  List<Object> montar(Cotacao cotacao, Produto produto);
}
