package com.example.demo.domain.service;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.example.demo.domain.exceptions.RegraDeNegocioException;
import com.example.demo.domain.ports.in.GeradorCotacaoService;
import com.example.demo.domain.ports.out.CotacaoRepositoryPort;
import com.example.demo.domain.service.assembler.CotacaoAssembler;
import com.example.demo.domain.service.complemento.ComplementoProcessor;
import com.example.demo.domain.service.model.Cotacao;
import com.example.demo.domain.service.model.Produto;
import com.example.demo.domain.service.validacao.CotacaoValidator;
import com.example.demo.ports.out.DadosProdutoClientPort;
import com.example.demo.ports.out.RegraCotacaoPort;

@Service 
public class GeradorCotacaoServiceImpl implements GeradorCotacaoService {

	private final Map<String, RegraCotacaoPort> regras;
    private final List<CotacaoValidator> validadores;

    private final CotacaoRepositoryPort cotacaoRepository;
    private final CotacaoAssembler assembler;
    private final List<ComplementoProcessor> processors;
    private final DadosProdutoClientPort dadosClient;
    
    public GeradorCotacaoServiceImpl(
            Map<String, RegraCotacaoPort> regras,
            List<CotacaoValidator> validadores,
            CotacaoRepositoryPort cotacaoRepository,
            CotacaoAssembler assembler,
            List<ComplementoProcessor> processors,
            DadosProdutoClientPort dadosClient) {

        this.regras = regras;
        this.validadores = validadores;
        this.cotacaoRepository = cotacaoRepository;
        this.assembler = assembler;
        this.processors = processors;
        this.dadosClient = dadosClient;
    }

	@Override
    public Cotacao gerarCotacao(Produto produto) {
		for (CotacaoValidator validador : validadores) {
            validador.validar(produto);
        }
        // Usa o tipo do produto como chave (ex: "10002")
        String tipo = produto.getTipo(); 
                
        // No Spring, a chave do Map é o nome do Bean.
        // Vamos usar o tipoRegra, que definiremos no Adapter.
        RegraCotacaoPort regra = regras.get(tipo);

        if (regra == null) {
            if (regra == null) {
                throw new RegraDeNegocioException("Regra de cotação não definida para o tipo: " + tipo);
            }
        }

        regra.aplicarRegra(produto);
        
        Cotacao cotacao = new Cotacao(produto.getNome(), produto.getCodigo(), regra.getClass().getSimpleName());
        Cotacao saved = cotacaoRepository.salvar(cotacao);

        // cria complementos plugáveis
        List<Object> complementos = assembler.montarComplementos(saved, produto);

        // delega para processadores especialistas
        processors.forEach(p -> p.processar(saved, complementos));

        return saved;
    }
	
	@Override
    public Cotacao gerarCotacaoByToken(String token) {        
        Produto produto = dadosClient.buscarDadosDeCotacao(token);
        
        return gerarCotacao(produto);
    }
}