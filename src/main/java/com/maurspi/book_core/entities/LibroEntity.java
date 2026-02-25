package com.maurspi.book_core.entities;

import com.maurspi.book_core.entities.embeddable.DatosPrestamo;
import com.maurspi.book_core.entities.pk.LibroId;
import com.maurspi.book_core.enums.Categoria;
import com.maurspi.book_core.state.EstadoLibro;
import com.maurspi.book_core.state.EstadoLibroConverter;

import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Embedded;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.*;

@Data
@Entity
@NoArgsConstructor // ⚠️ OBLIGATORIO para JPA (Hibernate necesita crear instancias vacías)
@AllArgsConstructor 
@Builder //Conversa con el Creator
@Table(name = "libros")
public class LibroEntity { //Anemic Domain Model, estudiar: https://www.paradigmadigital.com/dev/antipatron-modelos-anemicos-regreso-inicios/

    @EmbeddedId
    private LibroId id; // Traigo id, envuelvo la id en otra clase para darle robustez y no equivocarme
                        // con otros ids. Domain Driven Design (DDD)

    private String titulo;
    private String autor;
    private String editorial;
    @Enumerated(EnumType.STRING)
    private Categoria categoria;// Enum para el Factory (Novela, Tecnico, etc)

    // --- PATRÓN STATE ---
    @Convert(converter = EstadoLibroConverter.class)
    @Column(name="estado_actual")
    private EstadoLibro estado; //interfaz de comportamiento.-

    // -- PATRÓN DE COMPOSICIÓN
    @Embedded
    @Builder.Default 
    private DatosPrestamo datosPrestamo = new DatosPrestamo(); //inicio para evitar nullpointer

    // --- Métodos de Comportamiento (Delegación con patrón de estado) ---
    /* 
    public void prestar(String amigo) {
        // Delegamos al objeto Estado
        this.estado.prestar(this, amigo);
    }

    public void devolver() {
        this.estado.devolver(this);
    }  */ 
}
