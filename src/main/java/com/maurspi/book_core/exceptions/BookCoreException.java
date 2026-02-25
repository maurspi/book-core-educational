package com.maurspi.book_core.exceptions;

import java.time.LocalDateTime;

import lombok.Getter;

@Getter // Solo genera Getters. No necesitamos Setters ni Equals en una excepción.
public class BookCoreException extends RuntimeException { 

    private final String code; // 'final' porque una vez que explota, el código no cambia.
    private final LocalDateTime timestamp;

    // Constructor obligatorio para que puedas lanzarla
    public BookCoreException(String message, String code) {
        super(message); // Pasamos el mensaje al padre (RuntimeException)
        this.code = code;
        this.timestamp = LocalDateTime.now(); 
    }
}