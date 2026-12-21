package com.roteiroViagens.RoteiroViagens.exception;

import org.slf4j.LoggerFactory;
import org.slf4j.Logger;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.reactive.function.client.WebClientResponseException;



@RestControllerAdvice
public class Exceptions {
    private static final Logger log = LoggerFactory.getLogger(Exceptions.class);
    @ExceptionHandler(WebClientResponseException.class)
    public ResponseEntity<String> externalApiException(WebClientResponseException ex) {
        log.error("Falha na comunicação com API externa. Status: {} | Resposta: {}",
                ex.getStatusCode(), ex.getResponseBodyAsString(), ex);
        return ResponseEntity.status(502).body("Erro ao se comunicar com a API externa");
    }
}
