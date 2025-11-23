package com.example.demo.domain.service.complemento;

import java.util.List;

import com.example.demo.domain.service.model.Cotacao;

public interface ComplementoProcessor {
    void processar(Cotacao cotacao, List<Object> complementos);
}