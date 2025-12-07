package com.matera.poc.coreografia.compra.pacote.viagem.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.matera.poc.coreografia.compra.pacote.viagem.dto.NovaCompraRequest;
import com.matera.poc.coreografia.compra.pacote.viagem.service.CompraPacoteViagemService;

@RestController
@RequestMapping("/pacote-viagem")
public class CompraPacoteViagemController {

    public final CompraPacoteViagemService viagemService;

    public CompraPacoteViagemController(CompraPacoteViagemService viagemService) {
        this.viagemService = viagemService;
    }

    @PostMapping("/compra")
    public ResponseEntity<String> process(@RequestBody NovaCompraRequest request) {
        return ResponseEntity.ok(viagemService.processarCompra(request));
    }

}
