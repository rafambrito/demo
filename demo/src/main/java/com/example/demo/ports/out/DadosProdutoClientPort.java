package com.example.demo.ports.out;

import com.example.demo.domain.service.model.Produto;

public interface DadosProdutoClientPort {
	Produto buscarDadosDeCotacao(String token);
}
