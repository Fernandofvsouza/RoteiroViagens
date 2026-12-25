package com.roteiroViagens.RoteiroViagens.exception;

import org.slf4j.LoggerFactory;
import org.slf4j.Logger;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.reactive.function.client.WebClientRequestException;
import org.springframework.web.reactive.function.client.WebClientResponseException;



@RestControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);
    @ExceptionHandler(WebClientResponseException.class)
    public ResponseEntity<String> externalApiException(WebClientResponseException ex) {
        log.error("Falha na comunicação com API externa. Status: {} | Resposta: {}",
                ex.getStatusCode(), ex.getResponseBodyAsString(), ex);
        return ResponseEntity.status(502).body("Erro ao se comunicar com a API externa");
    }

    @ExceptionHandler(WebClientRequestException.class)
    public ResponseEntity<String> requestApiException(WebClientRequestException ex){
        log.error("Falha ao obter resposta do servidor. uri: {} | Message: {}", ex.getUri(), ex.getMessage(), ex);
        return ResponseEntity.status(502).body("Falha ao obter a resposta do servidor");
    }


    @ExceptionHandler(InvalidResponseException.class)
    public ResponseEntity<String> invalidResponseException(InvalidResponseException ex){
        log.error("A resposta da OpenAI não contém nenhum elemento do tipo 'message'.");
        return ResponseEntity.status(502).body("Não foi possível gerar o roteiro neste momento. Tente novamente.");
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> globalException(Exception ex){
        log.error("Ocorreu um erro inesperado ", ex);
        return ResponseEntity.status(500).body("Ocorreu um erro inesperado. Tente novamente mais tarde.");
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<String> validationErrorException(MethodArgumentNotValidException ex){
        return ResponseEntity.status(400).body("Erro de validação: " + ex.getBindingResult().getFieldError().getDefaultMessage());
    }




}
