package com.maurspi.book_core.api.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.maurspi.book_core.api.contracts.LibroContract;
import com.maurspi.book_core.api.request.LibroRequest;
import com.maurspi.book_core.api.response.CargaMasivaResponse;
import com.maurspi.book_core.api.response.LibroListadoResponse;
import com.maurspi.book_core.entities.LibroEntity;
import com.maurspi.book_core.mappers.LibroMapper;
import com.maurspi.book_core.services.LibroService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
public class LibroController implements LibroContract {

    private final LibroService libroService;
    private final LibroMapper libroMapper;

    @Override
    public ResponseEntity<LibroEntity> crear(@Valid LibroRequest crearLibroRequest) {

        LibroEntity libroNuevo = libroService.crear(crearLibroRequest);

        return ResponseEntity.ok(libroNuevo);

    }

    @Override
    public ResponseEntity<LibroEntity> prestar(String isbn, String amigo) {

        LibroEntity libroPrestar = libroService.prestar(isbn, amigo);

        return ResponseEntity.ok(libroPrestar);
    }

    @Override
    public ResponseEntity<LibroEntity> devolver(String isbn) {

        return ResponseEntity.ok(libroService.devolver(isbn));
    }

    @Override
    public List<LibroListadoResponse> listarTodos() {

        List<LibroEntity> entidades = libroService.listarTodos();

        // Opción con Stream si tu mapper no tiene método para listas
        return entidades.stream()
                .map(libroMapper::toResponse) // Referencia al método del mapper
                .toList();
    }

    @Override
    public ResponseEntity<CargaMasivaResponse> subirLote(List<LibroRequest> libroListaRequest) {
        // 1. Delegamos la lógica de negocio al servicio
        var resultado = libroService.guardarLote(libroListaRequest);

        // 2. Delegamos la construcción de la respuesta al mapper
        return ResponseEntity.ok(libroMapper.toCargaMasivaResponse(resultado));

    }
    @Override
    public ResponseEntity<Void> eliminarTodos() {
        // Delegamos la acción al servicio
        libroService.eliminarTodos();
        
        // Retornamos 204 No Content confirmando el éxito
        return ResponseEntity.noContent().build();
    }
}