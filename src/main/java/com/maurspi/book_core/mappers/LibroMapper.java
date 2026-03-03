package com.maurspi.book_core.mappers;

import org.springframework.stereotype.Component;
import com.maurspi.book_core.api.response.LibroListadoResponse;
import com.maurspi.book_core.entities.LibroEntity;
import java.util.List;

@Component
public class LibroMapper {

    // Convierte UNO
    public LibroListadoResponse toResponse(LibroEntity entity) {
        return LibroListadoResponse.builder()
                .isbn(entity.getId().getIsbn()) // Asumiendo que tu ID tiene el getter
                .titulo(entity.getTitulo())
                .autor(entity.getAutor())
                // .editorial(entity.getEditorial()) // Si tu response lo pide
                .build();
    }

    // Convierte LISTA (aprovechando el método anterior)
    public List<LibroListadoResponse> toResponseList(List<LibroEntity> entityList) {
        return entityList.stream()
                .map(this::toResponse)
                .toList();
    }
}