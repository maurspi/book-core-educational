package com.maurspi.book_core.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.maurspi.book_core.api.request.LibroRequest;
import com.maurspi.book_core.entities.LibroEntity;
import com.maurspi.book_core.entities.pk.LibroId;
import com.maurspi.book_core.factory.impl.LibroCreator;
import com.maurspi.book_core.repositories.LibroRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Transactional
@RequiredArgsConstructor
@Service
public class LibroService {

    private final LibroRepository libroRepository; // final para que funque la anotación @RequiredArgsConstructor
    private final LibroCreator libroCreator;

    public LibroEntity crear(LibroRequest crearLibroRequest) {
        if (libroRepository.existsById(new LibroId(crearLibroRequest.getIsbn()))) { // al tener id compuesto tengo que
                                                                                    // envolverlo con new LibroId, ya
                                                                                    // que no es string
            throw new RuntimeException("libro existente");
        }
        LibroEntity nuevoLibro = libroCreator.crearLibro(crearLibroRequest);

        return libroRepository.save(nuevoLibro);
    }
    // Método para guardar un lote completo de libros
    public List<LibroEntity> guardarLote(List<LibroRequest> listaRequest) {
        
        List<LibroEntity> librosNuevos = new ArrayList<>();

        for (LibroRequest request : listaRequest) {
            
            // 1. Si el libro ya existe paso de largo
            if (libroRepository.existsById(new LibroId(request.getIsbn()))) {
                continue; 
            }

            // 2. Con el factory creo un libro de la petición.
            LibroEntity nuevaEntidad = libroCreator.crearLibro(request);
            
            // 3. Agrego libros.
            librosNuevos.add(nuevaEntidad);
        }

        //4. Guardo todo el bloque de libros.
        if (!librosNuevos.isEmpty()) {
            return libroRepository.saveAll(librosNuevos);
        }
        //devolver el listado de libros insertados, al igual que listar()
        return librosNuevos; 
    }

    public LibroEntity prestar(String isbn, String amigo) {
        // 1. Busco el libro
        LibroEntity libro = libroRepository.findById(new LibroId(isbn))
                .orElseThrow(() -> new RuntimeException("Libro no encontrado"));
        // 2. Seteo el cambio de estado (patrónn State)


        libro.getEstado().prestar(libro,amigo);
        // 3. Lo escribo en la base
        return libroRepository.save(libro);
    }

    public LibroEntity devolver(String isbn) {
        LibroEntity libro = libroRepository.findById(new LibroId(isbn))
                .orElseThrow(() -> new RuntimeException("Libro no encontrado"));
        libro.getEstado().devolver(libro);
        return libroRepository.save(libro);
    }

    public List <LibroEntity> listarTodos(){
        List <LibroEntity> listar = libroRepository.findAll();
        return listar;
    }

   
}
