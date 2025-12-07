package com.matera.poc.reserva.carro.kafka.consumer;

import com.matera.poc.reserva.carro.dto.CompraPacoteMensagem;
import com.matera.poc.reserva.carro.kafka.producer.AluguelCarroProducer;
import com.matera.poc.reserva.carro.service.ReservaCarroService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class CompraPacoteViagemConsumer {

    private final ReservaCarroService reservaCarroService;
    private final AluguelCarroProducer aluguelCarroProducer;

    @KafkaListener(topics = "${topics.compra-pacote-viagem}", groupId = "${spring.kafka.consumer.group-id}")
    public void consumirCompraViagem(@Payload String mensagem) {
        log.info("Mensagem de compra de viagem recebida para carro: {}", mensagem);

        CompraPacoteMensagem compraPacote;
        try {
            compraPacote = CompraPacoteMensagem.fromPayload(mensagem);
        } catch (IllegalArgumentException e) {
            log.warn("Mensagem ignorada - formato inválido: {}", e.getMessage());
            return;
        }

        if (compraPacote.status() != CompraPacoteMensagem.StatusEvento.INICIAR) {
            log.info("Mensagem ignorada - status {} não inicia fluxo.", compraPacote.status());
            return;
        }

        log.info("Processando reserva de carro para compra {}", compraPacote.compraId());
        var statusEvento = reservaCarroService.processarReservaCarro(compraPacote);

        aluguelCarroProducer.enviarResultado(compraPacote, statusEvento);
    }
}
