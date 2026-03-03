package com.maurspi.book_core.mappers;

import org.springframework.stereotype.Component;

import com.maurspi.book_core.api.request.LibroRequest;
import com.maurspi.book_core.api.response.CargaMasivaResponse;
import com.maurspi.book_core.api.response.LibroListadoResponse;
import com.maurspi.book_core.entities.LibroEntity;
import com.maurspi.book_core.services.LibroService.ResultadoLote;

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
    public LibroListadoResponse toResponseFromRequest(LibroRequest request) {
        return LibroListadoResponse.builder()
                .isbn(request.getIsbn())
                .titulo(request.getTitulo())
                .autor(request.getAutor())
                .build();
    }

    public CargaMasivaResponse toCargaMasivaResponse(ResultadoLote resultado) {
        
        List<LibroListadoResponse> insertados = resultado.paraGuardar().stream()
                .map(this::toResponse)
                .toList();

        List<LibroListadoResponse> existentes = resultado.repetidos().stream()
                .map(this::toResponseFromRequest)
                .toList();

        String mensaje = insertados.isEmpty() 
            ? "No se insertó ningún libro. Todos los registros ya existían." 
            : "Proceso exitoso. Se insertaron " + insertados.size() + " libros.";

        return CargaMasivaResponse.builder()
                .insertados(insertados)
                .existentes(existentes)
                .mensaje(mensaje)
                .build();
    }
}