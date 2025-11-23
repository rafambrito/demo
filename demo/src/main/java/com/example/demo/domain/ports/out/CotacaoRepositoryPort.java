package com.example.demo.domain.ports.out;

import com.example.demo.domain.service.model.Cotacao;

public interface CotacaoRepositoryPort {
	/**
     * Verifica se existe uma cotação ativa para o cliente e produto.
     * @param clienteId O ID do cliente.
     * @param codigoProduto O código do produto.
     * @return true se houver uma cotação em andamento, false caso contrário.
     */
    boolean existeCotacaoEmAndamento(Long clientId, String codigoProduto);
    
    default String requerCotacaoVinculadaProduto() {
        return ""; // Padrão: Não requer cotação prévia
    }
    
    boolean existeCotacaoParaProduto(Long clienteId, String codigoPreRequisito);

	Cotacao salvar(Cotacao cotacao);
}
