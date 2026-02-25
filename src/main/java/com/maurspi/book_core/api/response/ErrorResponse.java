package com.maurspi.book_core.api.response;

import java.time.LocalDateTime;

import lombok.Builder;
import lombok.Data;
@Builder
@Data
public class ErrorResponse {
    
    private final String codigo;
    private final String mensaje;
    private final LocalDateTime localDateTime;
}
