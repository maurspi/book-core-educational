package com.maurspi.book_core.api.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder

//Se utiliza para responder en inserción individual o por lotes.

public class LibroListadoResponse {
    private String isbn;
    private String autor;
    private String titulo;
}
