package com.matera.poc.reserva.carro.kafka.producer;

import com.matera.poc.reserva.carro.dto.CompraPacoteMensagem;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class AluguelCarroProducer {

    private final KafkaTemplate<String, String> kafkaTemplate;

    @Value("${topics.aluguel-carro}")
    private String aluguelCarroTopic;

    public void enviarResultado(CompraPacoteMensagem mensagem, CompraPacoteMensagem.StatusEvento status) {
        String payload = String.join(";",
                mensagem.compraId(),
                status.name(),
                mensagem.clientId(),
                mensagem.modoFluxo().name(),
                mensagem.etapaErro().name()
        );

        log.info("Publicando resultado da reserva de carro no tópico {}: {}", aluguelCarroTopic, payload);
        kafkaTemplate.send(aluguelCarroTopic, mensagem.compraId(), payload);
    }
}
