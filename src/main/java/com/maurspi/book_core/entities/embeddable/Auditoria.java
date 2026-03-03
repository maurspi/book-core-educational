package com.maurspi.book_core.entities.embeddable;

import java.time.LocalDateTime;

import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;

public class Auditoria { // Al momento de dar uso a esta clase, implementar token , usuario y rol

    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaModificacion;
    private String usuarioModificacion;
    private String comentarios;

    //Ejecuto antes de insertar y antes de actualizar
    @PrePersist
    public void PrePersist(){
        this.fechaCreacion = LocalDateTime.now();
        this.fechaModificacion = LocalDateTime.now();
    }
    @PreUpdate
    public void preUpdate(){
        this.fechaModificacion = LocalDateTime.now();
    }
}
