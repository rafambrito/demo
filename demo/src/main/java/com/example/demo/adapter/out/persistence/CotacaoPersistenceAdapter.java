package com.example.demo.adapter.out.persistence;

import org.springframework.stereotype.Repository;

import com.example.demo.domain.ports.out.CotacaoRepositoryPort;
import com.example.demo.domain.service.model.Cotacao;

@Repository
public class CotacaoPersistenceAdapter implements CotacaoRepositoryPort {

    @Override
    public boolean existeCotacaoEmAndamento(Long clienteId, String codigoProduto) {
        // Lógica real de consulta ao banco
        return false;
    }
    
    @Override
    public boolean existeCotacaoParaProduto(Long clienteId, String codigoPreRequisito) {
        // Lógica real de consulta ao banco
        return false;
    }

    @Override
    public Cotacao salvar(Cotacao cotacao) {
        // Lógica real de persistência
        return cotacao; // Simulação
    }
}