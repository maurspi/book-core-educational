package com.maurspi.book_core.api.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.maurspi.book_core.api.contracts.LibroContract;
import com.maurspi.book_core.api.request.LibroRequest;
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
   public ResponseEntity<List<LibroListadoResponse>> subirLote(@Valid List<LibroRequest> libroListaRequest) {

    List<LibroEntity> subirBloque = libroService.guardarLote(libroListaRequest);
    List<LibroListadoResponse> response = libroMapper.toResponseList(subirBloque);
    
    return ResponseEntity.ok(response); //reutilizo el mapper de listarTodos

   }
    
}