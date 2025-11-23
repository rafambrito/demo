package com.example.demo.domain.service.validacao;

import java.util.Map;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import com.example.demo.domain.exceptions.RegraDeNegocioException;
import com.example.demo.domain.ports.out.CotacaoRepositoryPort;
import com.example.demo.domain.service.model.Produto;
import com.example.demo.ports.out.RegraCotacaoPort;

@Component
@Order(20)
public class RegraGeralDuplicidadeValidator implements CotacaoValidator {
    
    // Injeções necessárias para o validador
    private final CotacaoRepositoryPort repository;
    private final Map<String, RegraCotacaoPort> regras; 

    public RegraGeralDuplicidadeValidator(CotacaoRepositoryPort repository, 
                                          Map<String, RegraCotacaoPort> regras) {
        this.repository = repository;
        this.regras = regras;
    }

    @Override
    public void validar(Produto produto) {
        String codigoProduto = produto.getTipo();
        RegraCotacaoPort regra = regras.get(codigoProduto);

        // Se a regra não for encontrada, ou se não for um tipo de produto válido, 
        // a checagem é ignorada aqui para não causar NullPointerException no fluxo.
        if (regra == null) return; 

        // 1. O Validador pergunta ao Strategy (RegraCotacaoPort) se a checagem é necessária.
        if (regra.requerChecagemDuplicidade()) {
            
            Long clientId = produto.getClientId();
            
            // 2. Se for necessária (true), chama o Repositório.
            if (repository.existeCotacaoEmAndamento(clientId, codigoProduto)) {
                throw new RegraDeNegocioException(
                    "Cotação duplicada em andamento para o Produto " + codigoProduto
                );
            }
        }
        // Se requerChecagemDuplicidade() retornar false (como faria para o Produto C), 
        // este validador simplesmente não faz nada e retorna.
    }
}