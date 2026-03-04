package com.maurspi.book_core.enums;


public enum BookCoreErrorCode {

    // Catálogo de errores o mensajes.

    LIBRO_YA_PRESTADO("LIB-001", "El libro ya se encuentra prestado"),
    LIBRO_NO_ENCONTRADO("LIB-002", "No existe un libro con ese ISBN"),
    LIBRO_DISPONIBLE("LIB-003", "El libro se encuentra disponible"),
    ARCHIVO_VACIO("LIB-004", "Archivo sin datos"),
    ERROR_GENERICO("GEN-001", "Ocurrió un error inesperado"),
    LIBRO_EXISTENTE("LIB-005","El libro se encuentra registrado en nuestro sistema"),
    ERROR_ELIMINACION("LIB-006", "No se pudieron eliminar los libros debido a un conflicto de integridad en la base de datos");

    private final String code;
    private final String message;

    // Llenado de campos

    BookCoreErrorCode(String code, String message) {
        this.code = code;
        this.message = message;
    }

    public String getCode() { return code; }
    public String getMessage() { return message; }
}