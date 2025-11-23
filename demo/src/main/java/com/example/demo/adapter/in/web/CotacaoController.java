package com.example.demo.adapter.in.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.domain.ports.in.GeradorCotacaoService;
import com.example.demo.domain.service.model.Cotacao;
import com.example.demo.domain.service.model.ProdutoRcdc;

import io.swagger.v3.oas.annotations.tags.Tag;

@RestController // Marca como Controller REST (C do MVC)
@RequestMapping("/cotacao")
@Tag(name = "Cotação", description = "APIs de cotação")
public class CotacaoController {

    private final GeradorCotacaoService geradorService; // Injeta a Porta de Entrada

    // O Spring injeta a implementação do serviço (GeradorCotacaoServiceImpl)
    public CotacaoController(GeradorCotacaoService geradorService) {
        this.geradorService = geradorService;
    }

    @PostMapping("/produto")
    public Cotacao cotarByProduto(@RequestBody ProdutoRcdc produto) {
        return geradorService.gerarCotacao(produto);
    }
    
    @GetMapping("/byToken/{token}")
    public Cotacao cotarProdutoByToken(@PathVariable("token") String token) {
        return geradorService.gerarCotacaoByToken(token);
    }
}