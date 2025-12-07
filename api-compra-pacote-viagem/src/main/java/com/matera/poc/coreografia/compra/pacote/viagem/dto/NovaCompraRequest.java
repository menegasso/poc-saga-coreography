package com.matera.poc.coreografia.compra.pacote.viagem.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NovaCompraRequest {
    private String clientId;
    private ModoFluxo modoFluxo;
    private EtapaErro etapaErro;

    public enum ModoFluxo {
        SUCESSO,
        ERRO
    }

    public enum EtapaErro {
        RESERVA_CARRO,
        RESERVA_VOO,
        RESERVA_HOTEL,
        NONE
    }
}
