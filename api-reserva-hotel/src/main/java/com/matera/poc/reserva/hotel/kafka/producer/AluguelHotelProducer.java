package com.matera.poc.reserva.hotel.kafka.producer;

import com.matera.poc.reserva.hotel.dto.CompraPacoteMensagem;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class AluguelHotelProducer {

    private final KafkaTemplate<String, String> kafkaTemplate;

    @Value("${topics.reserva-hotel}")
    private String reservaHotelTopic;

    public void enviarResultado(CompraPacoteMensagem mensagem, CompraPacoteMensagem.StatusEvento status) {
        String payload = String.join(";",
                mensagem.compraId(),
                status.name(),
                mensagem.clientId(),
                mensagem.modoFluxo().name(),
                mensagem.etapaErro().name());

        log.info("Publicando resultado da reserva de hotel no tópico {}: {}", reservaHotelTopic, payload);
        kafkaTemplate.send(reservaHotelTopic, mensagem.compraId(), payload);
    }
}
