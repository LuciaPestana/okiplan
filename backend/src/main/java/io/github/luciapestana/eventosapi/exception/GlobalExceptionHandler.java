package io.github.luciapestana.eventosapi.exception;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RecursoNoEncontradoException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorRespuesta manejarNoEncontrado(RecursoNoEncontradoException ex) {
        return new ErrorRespuesta(404, ex.getMessage(), LocalDateTime.now());
    }

    @ExceptionHandler(ConflictoException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorRespuesta manejarConflicto(ConflictoException ex) {
        return new ErrorRespuesta(409, ex.getMessage(), LocalDateTime.now());
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorRespuesta manejarIntegridad(DataIntegrityViolationException ex) {
        return new ErrorRespuesta(409, "No se puede completar la operación porque hay datos relacionados", LocalDateTime.now());
    }
}
