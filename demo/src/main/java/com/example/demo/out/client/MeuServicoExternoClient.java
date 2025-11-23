package com.example.demo.out.client;

import com.example.demo.adapter.out.client.response.CotacaoExternaResponse;

public interface MeuServicoExternoClient {
	
	CotacaoExternaResponse getDados(String token);
}
