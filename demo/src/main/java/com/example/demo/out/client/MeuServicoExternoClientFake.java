package com.example.demo.out.client;
import com.example.demo.adapter.out.client.response.CotacaoExternaResponse;

public class MeuServicoExternoClientFake implements MeuServicoExternoClient {

	@Override
	public CotacaoExternaResponse getDados(String token) {
		CotacaoExternaResponse response = new CotacaoExternaResponse();
		response.setIdCliente(12345L);
		response.setCodProduto(10002); 
		response.setNomeProduto("PET Para Teste");
		response.setCodRamo(540);
        return response;
	}

}
