package com.maurspi.book_core.entities.embeddable;

import java.time.LocalDateTime;

import jakarta.persistence.Embeddable;
import lombok.Data;

@Data
@Embeddable
public class DatosPrestamo {
    private String prestadoA;
    private  LocalDateTime fechaPrestamo;

    public void limpiar() { //Helper para blanquear una vez devuelto
        this.prestadoA = null;
        this.fechaPrestamo = null;
    }
    public void registrarPrestamo(String amigo) { //Helper para asignar
        this.prestadoA = amigo;
        this.fechaPrestamo = LocalDateTime.now();
    }
}
