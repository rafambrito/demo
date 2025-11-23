package com.example.demo.domain.service.validacao;

import java.util.Map;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import com.example.demo.domain.exceptions.RegraDeNegocioException;
import com.example.demo.domain.ports.out.CotacaoRepositoryPort;
import com.example.demo.domain.service.model.Produto;
import com.example.demo.ports.out.RegraCotacaoPort;

@Component
@Order(10)
public class ValidacaoPreRequisitoCotacaoValidator implements CotacaoValidator {
    
    private final CotacaoRepositoryPort repository;
    private final Map<String, RegraCotacaoPort> regras;

    public ValidacaoPreRequisitoCotacaoValidator(CotacaoRepositoryPort repository, 
                                                  Map<String, RegraCotacaoPort> regras) {
        this.repository = repository;
        this.regras = regras;
    }

    @Override
    public void validar(Produto produto) {
        RegraCotacaoPort regra = regras.get(produto.getTipo());
        if (regra == null) return;

        // O Strategy diz qual é o produto pré-requisito (ex: "10001")
        String codigoPreRequisito = regra.requerCotacaoPreviaProduto();

        // 1. Checa o sinal
        if (!codigoPreRequisito.isEmpty()) {
            
            // 2. Se houver um pré-requisito, checa o repositório
            // NOTA: É necessário um método no repositório que checa a existência de *qualquer* cotação
            // para um produto específico, não apenas a cotação atual.
            boolean existeCotacaoPrevia = repository.existeCotacaoParaProduto(
                produto.getClientId(), 
                codigoPreRequisito
            );
            
            if (!existeCotacaoPrevia) {
                throw new RegraDeNegocioException(
                    "A cotação para o Produto " + produto.getTipo() + " requer uma cotação prévia do produto " + codigoPreRequisito + "."
                );
            }
        }
    }
}