package com.example.demo.adapter.out.builder;

import java.util.ArrayList;
import java.util.List;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import com.example.demo.domain.ports.out.CotacaoAssemblerPort;
import com.example.demo.domain.service.model.Cotacao;
import com.example.demo.domain.service.model.Produto;
import com.example.demo.ports.out.CotacaoComplementoBuilderPort;

/**
 * Agrega todos os CotacaoComplementoBuilderPort e executa-os em ordem.
 */
@Component
@Order(200)
public class CotacaoAssemblerAdapter implements CotacaoAssemblerPort {

    private final List<CotacaoComplementoBuilderPort> builders;

    public CotacaoAssemblerAdapter(List<CotacaoComplementoBuilderPort> builders) {
        this.builders = builders;
    }

    @Override
    public List<Object> montarComplementos(Cotacao cotacao, Produto produto) {
        List<Object> complementos = new ArrayList<>();
        for (CotacaoComplementoBuilderPort b : builders) {
            if (b.suporta(produto)) {
                List<Object> montados = b.montar(cotacao, produto);
                if (montados != null && !montados.isEmpty()) {
                    complementos.addAll(montados);
                }
            }
        }
        return complementos;
    }
}
