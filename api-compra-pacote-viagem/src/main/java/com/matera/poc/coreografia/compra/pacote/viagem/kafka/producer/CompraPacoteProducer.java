package com.matera.poc.coreografia.compra.pacote.viagem.kafka.producer;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.matera.poc.coreografia.compra.pacote.viagem.dto.NovaCompraRequest;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class CompraPacoteProducer {

    private final KafkaTemplate<String, String> kafkaTemplate;

    @Value("${topics.compra-pacote}")
    private String topicoCompraPacote;

    public void enviarEvento(String compraId, NovaCompraRequest request) {
        String payload = montarPayload(compraId, request, "INICIAR");
        kafkaTemplate.send(topicoCompraPacote, compraId, payload);
        log.info("Evento de compra publicado no tópico {}: {}", topicoCompraPacote, payload);
    }

    public void enviarSucesso(String compraId, NovaCompraRequest request) {
        String payload = montarPayload(compraId, request, "SUCESSO");
        kafkaTemplate.send(topicoCompraPacote, compraId, payload);
        log.info("Evento de sucesso publicado no tópico {}: {}", topicoCompraPacote, payload);
    }

    public void enviarFalha(String compraId, NovaCompraRequest request) {
        String payload = montarPayload(compraId, request, "FALHA");
        kafkaTemplate.send(topicoCompraPacote, compraId, payload);
        log.info("Evento de falha publicado no tópico {}: {}", topicoCompraPacote, payload);
    }

    private String montarPayload(String compraId, NovaCompraRequest request, String status) {
        String modoFluxo = request.getModoFluxo() != null
                ? request.getModoFluxo().name()
                : NovaCompraRequest.ModoFluxo.SUCESSO.name();
        String etapaErro = request.getEtapaErro() != null
                ? request.getEtapaErro().name()
                : NovaCompraRequest.EtapaErro.NONE.name();
        String cliente = request.getClientId() != null ? request.getClientId() : "";
        return String.join(";", compraId, status, cliente, modoFluxo, etapaErro);
    }

}
