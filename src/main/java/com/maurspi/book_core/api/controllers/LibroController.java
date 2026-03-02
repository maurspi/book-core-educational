package com.maurspi.book_core.api.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.maurspi.book_core.api.contracts.LibroContract;
import com.maurspi.book_core.api.request.LibroRequest;
import com.maurspi.book_core.api.response.LibroListadoResponse;
import com.maurspi.book_core.entities.LibroEntity;
import com.maurspi.book_core.services.LibroService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
@RestController
public class LibroController implements LibroContract{

    
    private final LibroService libroService;

   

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
        // 1. Traemos la caja de entidades
        List<LibroEntity> listarLibros = libroService.listarTodos();

        // 2. Transformamos la caja (Stream)
        List<LibroListadoResponse> nuevaLista = listarLibros.stream()
            .map(libro -> {
                return LibroListadoResponse.builder()
                    .isbn(libro.getId().getIsbn()) // Sacamos el ISBN del ID compuesto
                    .autor(libro.getAutor())
                    .titulo(libro.getTitulo())
                    .build(); // <--- FALTA 1: ¡El .build() es obligatorio para terminar el objeto!
            }) // <--- FALTA 2: Cerramos la llave del lambda y el paréntesis del map
            .toList(); // <--- FALTA 3: Convertimos el Stream final en una Lista

        return nuevaLista;
    }

   @Override
   public ResponseEntity<List<LibroEntity>> subirLote(@Valid List<LibroRequest> libroListaRequest) {

    List<LibroEntity> subirBloque = libroService.guardarLote(libroListaRequest);
    
    return ResponseEntity.ok(subirBloque);

   }
    
}