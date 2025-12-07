package com.matera.poc.reserva.hotel.kafka.consumer;

import com.matera.poc.reserva.hotel.dto.CompraPacoteMensagem;
import com.matera.poc.reserva.hotel.kafka.producer.AluguelHotelProducer;
import com.matera.poc.reserva.hotel.service.ReservaHotelService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class CompraPacoteViagemHotelConsumer {

    private final ReservaHotelService reservaHotelService;
    private final AluguelHotelProducer aluguelHotelProducer;

    @KafkaListener(topics = "${topics.aluguel-carro}", groupId = "${spring.kafka.consumer.group-id}")
    public void consumirAluguelCarro(@Payload String payload) {
        log.info("Mensagem de aluguel de carro recebida para hotel: {}", payload);

        CompraPacoteMensagem mensagem;
        try {
            mensagem = CompraPacoteMensagem.fromPayload(payload);
        } catch (IllegalArgumentException e) {
            log.warn("Mensagem descartada - formato inválido: {}", e.getMessage());
            return;
        }

        if (mensagem.status() != CompraPacoteMensagem.StatusEvento.INICIAR) {
            log.info("Mensagem ignorada - status {} não inicia reserva de hotel.", mensagem.status());
            return;
        }

        var statusResposta = reservaHotelService.processarReservaHotel(mensagem);
        aluguelHotelProducer.enviarResultado(mensagem, statusResposta);
    }
}
