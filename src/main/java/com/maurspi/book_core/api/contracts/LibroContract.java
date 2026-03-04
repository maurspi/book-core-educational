package com.maurspi.book_core.api.contracts;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;


import com.maurspi.book_core.api.request.LibroRequest;
import com.maurspi.book_core.api.response.CargaMasivaResponse;
import com.maurspi.book_core.api.response.LibroListadoResponse;
import com.maurspi.book_core.entities.LibroEntity;

import jakarta.validation.Valid;

@RequestMapping("/v1/libros")
public interface LibroContract { // Patrón Contract First. Defino el qué y como se llama desde afuera(http)

    @PostMapping
    public ResponseEntity<LibroEntity> crear(@RequestBody @Valid LibroRequest crearLibroRequest);

    @PutMapping("/{isbn}/prestar")
    public ResponseEntity<LibroEntity> prestar(@PathVariable String isbn, @RequestParam String amigo);

    @PutMapping("/{isbn}/devolver")
    public ResponseEntity<LibroEntity> devolver(@PathVariable String isbn);

    @GetMapping("/listar")
    public List<LibroListadoResponse> listarTodos();

    @PostMapping("/batch") //ESCUCHO AL BACK QUE ME MANDA LOS DATOS PROCESADO EN JSON
    public ResponseEntity <CargaMasivaResponse> subirLote (@RequestBody @Valid List<LibroRequest>libroListaRequest);

    @DeleteMapping("/todos")
    ResponseEntity<Void> eliminarTodos();
}
