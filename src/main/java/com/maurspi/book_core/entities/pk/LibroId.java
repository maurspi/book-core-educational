package com.maurspi.book_core.entities.pk;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class LibroId {
    private static final long serialVersionUID = 1L;
    private String isbn;

    // Constructor auxiliar para crear ids fácil: new LibroId("12345")
    public static LibroId of(String isbn) {
        return new LibroId(isbn);
    }
}
