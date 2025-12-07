package com.matera.poc.coreografia.compra.pacote.viagem.service;

import com.matera.poc.coreografia.compra.pacote.viagem.dto.NovaCompraRequest;
import com.matera.poc.coreografia.compra.pacote.viagem.kafka.producer.CompraPacoteProducer;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
@Slf4j
public class CompraPacoteViagemService {

    private final CompraPacoteProducer compraPacoteProducer;

    public String processarCompra(NovaCompraRequest request) {
        String compraId = UUID.randomUUID().toString();
        log.info("Iniciando publicação da compra {} para cliente {}", compraId, request.getClientId());
        compraPacoteProducer.enviarEvento(compraId, request);
        return "Solicitação de compra " + compraId + " enviada para processamento.";
    }
}
