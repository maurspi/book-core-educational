package com.maurspi.book_core.enums;


public enum BookCoreErrorCode {

    // 1. Aquí defines tus casos (El Catálogo)
    LIBRO_YA_PRESTADO("LIB-001", "El libro ya se encuentra prestado"),
    LIBRO_NO_ENCONTRADO("LIB-002", "No existe un libro con ese ISBN"),
    LIBRO_DISPONIBLE("LIB-003", "El libro se encuentra disponible"),
    ARCHIVO_VACIO("LIB-004", "Archivo sin datos"),
    ERROR_GENERICO("GEN-001", "Ocurrió un error inesperado");

    private final String code;
    private final String message;

    // 3. Un constructor privado (Java lo usa internamente para llenar los campos)
    BookCoreErrorCode(String code, String message) {
        this.code = code;
        this.message = message;
    }

    // 4. Getters (Para que la excepción pueda leerlos)
    public String getCode() { return code; }
    public String getMessage() { return message; }
}