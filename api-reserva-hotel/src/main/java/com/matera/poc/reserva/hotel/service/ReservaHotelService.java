package com.matera.poc.reserva.hotel.service;

import com.matera.poc.reserva.hotel.dto.CompraPacoteMensagem;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class ReservaHotelService {

    public CompraPacoteMensagem.StatusEvento processarReservaHotel(CompraPacoteMensagem mensagem) {
        log.info("Iniciando processamento de reserva de hotel para compra {}", mensagem.compraId());

        boolean falhaSolicitada = mensagem.modoFluxo() == CompraPacoteMensagem.ModoFluxo.ERRO
                && mensagem.etapaErro() == CompraPacoteMensagem.EtapaErro.RESERVA_HOTEL;

        if (falhaSolicitada) {
            log.error("Falha solicitada na etapa de RESERVA_HOTEL para compra {}", mensagem.compraId());
            return CompraPacoteMensagem.StatusEvento.FALHA;
        }

        log.info("Reserva de hotel concluída, liberando próxima etapa para compra {}", mensagem.compraId());
        return CompraPacoteMensagem.StatusEvento.INICIAR;
    }
}
