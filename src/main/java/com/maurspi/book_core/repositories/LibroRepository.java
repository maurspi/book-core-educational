package com.maurspi.book_core.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.maurspi.book_core.entities.LibroEntity;
import com.maurspi.book_core.entities.pk.LibroId;

public interface LibroRepository extends JpaRepository<LibroEntity, LibroId>{
    
}
