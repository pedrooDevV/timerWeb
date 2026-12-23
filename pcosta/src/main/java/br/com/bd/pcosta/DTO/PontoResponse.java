package br.com.bd.pcosta.DTO;

import java.time.LocalDateTime;
import java.util.Date;

public record PontoResponse(
        Long nome,
        String tempo,
        LocalDateTime horario_entrada
) {
}
