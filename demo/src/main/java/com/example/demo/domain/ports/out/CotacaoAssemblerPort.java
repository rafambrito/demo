package com.example.demo.domain.ports.out;

import java.util.List;

import com.example.demo.domain.service.model.Cotacao;
import com.example.demo.domain.service.model.Produto;

public interface CotacaoAssemblerPort {
	List<Object> montarComplementos(Cotacao cotacao, Produto produto);
}
