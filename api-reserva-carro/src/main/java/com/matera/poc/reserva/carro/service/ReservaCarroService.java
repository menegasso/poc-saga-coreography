package com.matera.poc.reserva.carro.service;

import com.matera.poc.reserva.carro.dto.CompraPacoteMensagem;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class ReservaCarroService {

    public CompraPacoteMensagem.StatusEvento processarReservaCarro(CompraPacoteMensagem mensagem) {
        log.info("Iniciando processamento de reserva de carro para compra {} e cliente {}", mensagem.compraId(), mensagem.clientId());

        boolean falhaSolicitada = mensagem.modoFluxo() == CompraPacoteMensagem.ModoFluxo.ERRO
                && mensagem.etapaErro() == CompraPacoteMensagem.EtapaErro.RESERVA_CARRO;

        if (falhaSolicitada) {
            log.error("Falha solicitada na etapa de RESERVA_CARRO para compra {}", mensagem.compraId());
            return CompraPacoteMensagem.StatusEvento.FALHA;
        }

        log.info("Reserva de carro concluída com sucesso para compra {}", mensagem.compraId());
        return CompraPacoteMensagem.StatusEvento.INICIAR;
    }
}
