package io.github.luciapestana.eventosapi.exception;

import java.time.LocalDateTime;

public record ErrorRespuesta(int estado, String mensaje, LocalDateTime fecha) {
}