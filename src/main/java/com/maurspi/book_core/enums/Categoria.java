package com.maurspi.book_core.enums;

public enum Categoria {
    
    NOVELA("Novela y Narrativa"),
    TECNOLOGIA("Tecnología y Programación"),
    HISTORIA("Historia y Política"),
    COMIC("Cómics y Manga"),
    FANTASY("Fantasía"),
    GOTICO("Gotico"),
    COCINA("Gastronomía"),
    AUTOAYUDA("Desarrollo Personal"),
    OTRO("Otros");

    private final String descripcion;

    Categoria(String descripcion) {
        this.descripcion = descripcion;
    }
    
    // Método helper por si alguna vez necesitas buscar por texto.
    public static Categoria fromString(String texto) {
        for (Categoria c : Categoria.values()) {
            if (c.descripcion.equalsIgnoreCase(texto) || c.name().equalsIgnoreCase(texto)) {
                return c;
            }
        }
        return OTRO;
    }
}
