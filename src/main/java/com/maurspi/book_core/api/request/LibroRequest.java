package com.maurspi.book_core.api.request;

import jakarta.validation.constraints.NotBlank; // Para validar que no vengan vacíos
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

//Request para insertar libro a mano, sin listado csv
public class LibroRequest {
    @NotBlank(message = "El ISBN es obligatorio")
    private String isbn;
    @NotBlank(message = "El título es obligatorio")
    private String titulo;
    private String autor;
    private String editorial;
    private String categoria;
}
