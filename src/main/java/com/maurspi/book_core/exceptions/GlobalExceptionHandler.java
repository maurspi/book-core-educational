package com.maurspi.book_core.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import com.maurspi.book_core.api.response.ErrorResponse;
import com.maurspi.book_core.exceptions.business.LibroDisponibilidadErrors;

@RestControllerAdvice // <--- 1. Esto le dice a Spring: "Soy el manejador global"
public class GlobalExceptionHandler {

    // 2. Este método se activa SOLO cuando explota una "LibroNoDisponibleException"
    @ExceptionHandler(LibroDisponibilidadErrors.class)
    public ResponseEntity<ErrorResponse> handleLibroNoDisponible(LibroDisponibilidadErrors ex) {

        // 3. Fabricamos la respuesta bonita (DTO) usando los datos de la excepción
        ErrorResponse error = ErrorResponse.builder()
                .codigo(ex.getCode())       // Sacamos el código (ej: LIB-001)
                .mensaje(ex.getMessage())   // Sacamos el mensaje (ej: El libro ya está prestado...)
                .localDateTime(ex.getTimestamp())
                .build();

        // 4. Devolvemos un 409 CONFLICT (Error de lógica de negocio)
        return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
    }
}