package com.matera.poc.reserva.hotel.dto;

public record CompraPacoteMensagem(
        String compraId,
        StatusEvento status,
        String clientId,
        ModoFluxo modoFluxo,
        EtapaErro etapaErro
) {
    private static final int TOTAL_CAMPOS = 5;

    public static CompraPacoteMensagem fromPayload(String payload) {
        if (payload == null || payload.isBlank()) {
            throw new IllegalArgumentException("Payload da compra está vazio");
        }

        String[] campos = payload.split(";");
        if (campos.length != TOTAL_CAMPOS) {
            throw new IllegalArgumentException(
                    "Payload inválido, esperado formato compraId;status;clientId;modoFluxo;etapaErro");
        }

        return new CompraPacoteMensagem(
                campos[0].trim(),
                StatusEvento.valueOf(campos[1].trim()),
                campos[2].trim(),
                ModoFluxo.valueOf(campos[3].trim()),
                EtapaErro.valueOf(campos[4].trim()));
    }

    public enum StatusEvento {
        INICIAR,
        SUCESSO,
        FALHA
    }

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

