package com.example.demo.adapter.in.web;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.demo.adapter.in.web.response.ErroResponse;
import com.example.demo.domain.exceptions.ProdutoNaoEncontradoException;
import com.example.demo.domain.exceptions.RegraDeNegocioException;

@RestControllerAdvice
public class GlobalExceptionHandler {
	// 1. Declarar o Logger manualmente
    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);
    
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErroResponse> handleGeneralException(Exception ex) {
        
        // 2. Usar o logger para imprimir o stack trace
        log.error("Erro interno do servidor durante o processamento da requisição.", ex);

        HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR;
        
        ErroResponse erro = new ErroResponse(status.value(), "Ocorreu um erro interno: " + ex.getMessage());
        
        return new ResponseEntity<>(erro, status);
    }
    // 1. Tratamento para Regras de Negócio (400 Bad Request)
    @ExceptionHandler(RegraDeNegocioException.class)
    public ResponseEntity<ErroResponse> handleRegraDeNegocioException(RegraDeNegocioException ex) {
        // HTTP 400 - O cliente enviou dados que violam uma regra
        HttpStatus status = HttpStatus.BAD_REQUEST;
        
        ErroResponse erro = new ErroResponse(status.value(), ex.getMessage());
        
        return new ResponseEntity<>(erro, status);
    }

    // 2. Tratamento para Entidade Não Encontrada (404 Not Found)
    @ExceptionHandler(ProdutoNaoEncontradoException.class)
    public ResponseEntity<ErroResponse> handleProdutoNaoEncontradoException(ProdutoNaoEncontradoException ex) {
        // HTTP 404 - O recurso solicitado não existe
        HttpStatus status = HttpStatus.NOT_FOUND;

        ErroResponse erro = new ErroResponse(status.value(), ex.getMessage());

        return new ResponseEntity<>(erro, status);
    }
}