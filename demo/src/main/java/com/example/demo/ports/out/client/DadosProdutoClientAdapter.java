package com.example.demo.ports.out.client;

import org.springframework.stereotype.Component;

import com.example.demo.adapter.out.client.response.CotacaoExternaResponse;
import com.example.demo.domain.factory.ProdutoFactory;
import com.example.demo.domain.service.model.Produto;
import com.example.demo.out.client.MeuServicoExternoClient;
import com.example.demo.ports.out.DadosProdutoClientPort;

@Component
public class DadosProdutoClientAdapter implements DadosProdutoClientPort {
    
	private final MeuServicoExternoClient client;
    private final ProdutoFactory produtoFactory; 

    public DadosProdutoClientAdapter(MeuServicoExternoClient client, ProdutoFactory produtoFactory) {
        this.client = client;
        this.produtoFactory = produtoFactory;
    }
    
    @Override
    public Produto buscarDadosDeCotacao(String token) {
    	CotacaoExternaResponse response = client.getDados(token);

        // 1. Usa a Fábrica para criar a instância correta
        Produto produto = produtoFactory.criarProduto(response.getCodProduto()); 

        // 2. Mapeia os dados no objeto concreto criado
        return toDomainProduto(response, produto);
    }
    
	private Produto toDomainProduto(CotacaoExternaResponse response, Produto produto) {
        
        // Aqui você faz o mapeamento genérico (aplicável a todos):
        produto.setCodigo(response.getCodProduto());
        produto.setNome(response.getNomeProduto());
        produto.setRamo(response.getCodRamo());
        // ... set todos os campos comuns
        
        return produto;
    }
}