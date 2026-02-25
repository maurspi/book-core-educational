package com.maurspi.book_core.api.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LibroListadoResponse {
    private String isbn;
    private String autor;
    private String titulo;
}
