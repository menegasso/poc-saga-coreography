package com.matera.poc.coreografia.compra.pacote.viagem.kafka.consumer;

import com.matera.poc.coreografia.compra.pacote.viagem.kafka.producer.CompraPacoteProducer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class CompraPacoteConsumer {

    private final CompraPacoteProducer compraPacoteProducer;
    
    @KafkaListener(topics = "${topics.reserva-voo}", groupId = "${spring.kafka.consumer.group-id}")
    public void consumirReservaVoo(@Payload String mensagem) {
        log.info("Mensagem de reserva de voo recebida (ciclo completo): {}", mensagem);

        String idViagem = mensagem.split(";")[0];
        
        log.info("Pacote de viagem {} comprado com sucesso! Todas as reservas foram concluídas.", idViagem);

        //compraPacoteProducer.enviarSucesso(idViagem);
    }
}
