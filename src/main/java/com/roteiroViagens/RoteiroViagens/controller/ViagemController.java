package com.roteiroViagens.RoteiroViagens.controller;

import com.roteiroViagens.RoteiroViagens.dto.ViagemRequest;
import com.roteiroViagens.RoteiroViagens.service.ViagemService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/viagem")
public class ViagemController {

    private ViagemService viagemService;

    public ViagemController(ViagemService viagemService) {
        this.viagemService = viagemService;
    }

    @PostMapping("/roteiros")
    public Mono<String> criarViagem(@Valid @RequestBody ViagemRequest viagemRequest) {
        return viagemService.gerarRoteiro(viagemRequest);

    }

}
