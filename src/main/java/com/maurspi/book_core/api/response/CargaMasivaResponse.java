package com.maurspi.book_core.api.response;

import java.util.List;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CargaMasivaResponse {
    private List<LibroListadoResponse> insertados;
    private List<LibroListadoResponse> existentes;
    private String mensaje;
}