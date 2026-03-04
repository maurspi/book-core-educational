package com.maurspi.book_core.services;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import com.maurspi.book_core.api.request.LibroRequest;
import com.maurspi.book_core.entities.LibroEntity;
import com.maurspi.book_core.entities.pk.LibroId;
import com.maurspi.book_core.enums.BookCoreErrorCode;
import com.maurspi.book_core.exceptions.BookCoreException;
import com.maurspi.book_core.exceptions.business.LibroErrors;
import com.maurspi.book_core.factory.impl.LibroCreator;
import com.maurspi.book_core.repositories.LibroRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Transactional
@RequiredArgsConstructor
@Service
public class LibroService {

    private final LibroRepository libroRepository; 
    private final LibroCreator libroCreator;

    public LibroEntity crear(LibroRequest crearLibroRequest) {
        if (libroRepository.existsById(new LibroId(crearLibroRequest.getIsbn()))) { // al tener id compuesto tengo que
                                                                                    // envolverlo con new LibroId, ya
                                                                                    // que no es string
            throw new LibroErrors(BookCoreErrorCode.LIBRO_EXISTENTE);
        }
        LibroEntity nuevoLibro = libroCreator.crearLibro(crearLibroRequest);

        return libroRepository.save(nuevoLibro);
    }

    // Para simplificar, creamos un "record" o clase interna temporal para devolver
    // ambas listas
    public record ResultadoLote(List<LibroEntity> paraGuardar, List<LibroRequest> repetidos) {
    }

    public ResultadoLote guardarLote(List<LibroRequest> listaRequest) { //Este contiene lógica de negocio, no es facade
                                                                        //a diferencia de crear()que solo orquesta.
        List<LibroEntity> librosNuevos = new ArrayList<>();
        List<LibroRequest> librosRepetidos = new ArrayList<>();

        // Memoria para recordar qué ISBNs ya leímos en este CSV
        Set<String> isbnsVistosEnCSV = new HashSet<>();

        for (LibroRequest request : listaRequest) {

            String isbnActual = request.getIsbn();

            // 1. FILTRO DE ARCHIVO: ¿Ya procesamos este ISBN en una fila anterior del CSV?
            // Si es así, lo saltamos por completo para que no se duplique en el JSON de
            // respuesta.
            if (isbnsVistosEnCSV.contains(isbnActual)) {
                continue;
            }

            // Lo anotamos en nuestra libreta temporal para acordarnos en la próxima vuelta
            isbnsVistosEnCSV.add(isbnActual);

            // 2. Valido que en la base esten los libros.

            if (libroRepository.existsById(new LibroId(isbnActual))) {
                librosRepetidos.add(request); // A la lista de rechazados (solo entrará 1 vez)
                continue;
            }

            
            // **** FACTORY METHOD ****
            // Delego la creación al creator ahorrandome instanciación new LibroEntity(...)
            LibroEntity nuevaEntidad = libroCreator.crearLibro(request);
            librosNuevos.add(nuevaEntidad);
        }

        // 4. Guardado masivo
        if (!librosNuevos.isEmpty()) {
            librosNuevos = libroRepository.saveAll(librosNuevos);
        }

        return new ResultadoLote(librosNuevos, librosRepetidos);
    }

    public LibroEntity prestar(String isbn, String amigo) {
        // 1. Busco el libro
        LibroEntity libro = libroRepository.findById(new LibroId(isbn))
                .orElseThrow(() -> new LibroErrors(BookCoreErrorCode.LIBRO_NO_ENCONTRADO));
       
                libro.getEstado().prestar(libro, amigo);   // 2. Seteo el cambio de estado (patrónn State)
                //     ↑          ↑
                //   Estado    Comportamiento
        
        // 3. Updateo
        return libroRepository.save(libro);
    }

    public LibroEntity devolver(String isbn) {
        LibroEntity libro = libroRepository.findById(new LibroId(isbn))
                .orElseThrow(() -> new LibroErrors(BookCoreErrorCode.LIBRO_NO_ENCONTRADO));
        
        libro.getEstado().devolver(libro); //Devuelvo 
                                                       // 2. Seteo el cambio de estado (patrónn State)
        return libroRepository.save(libro);
    }

    public List<LibroEntity> listarTodos() {
        List<LibroEntity> listar = libroRepository.findAll();
        return listar;
    }
    @Transactional
public void eliminarTodos() {
    try {
        libroRepository.deleteAllInBatch();
    } catch (DataIntegrityViolationException e) {
        // Capturamos el error de base de datos (ej. claves foráneas)
        // y lanzamos tu excepción controlada con el nuevo Enum
        throw new LibroErrors(BookCoreErrorCode.ERROR_ELIMINACION);
    } catch (Exception e) {
        // Un "catch-all" para cualquier otro problema raro
        throw new LibroErrors(BookCoreErrorCode.ERROR_GENERICO);
    }
}

}
