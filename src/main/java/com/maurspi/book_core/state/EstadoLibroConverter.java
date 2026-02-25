package com.maurspi.book_core.state;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import com.maurspi.book_core.state.impl.DisponibleState;
import com.maurspi.book_core.state.impl.PrestadoState;

// autoApply = true hace que se aplique solo cada vez que JPA vea un 'EstadoLibro'
@Converter(autoApply = true)
public class EstadoLibroConverter implements AttributeConverter<EstadoLibro, String> {

    // PASO 1: De Java a SQL (Al guardar)
    @Override
    public String convertToDatabaseColumn(EstadoLibro estado) {
        if (estado == null) {
            return null; // O podrías devolver "DISPONIBLE" por defecto
        }
        // Aquí usamos el método getDatos() (o getNombre()) de tu interfaz
        return estado.getDatos(); 
    }

    // PASO 2: De SQL a Java (Al leer de la DB)
    @Override
    public EstadoLibro convertToEntityAttribute(String dbData) {
        if (dbData == null || dbData.isEmpty()) {
            return new DisponibleState(); // Valor por defecto si es null
        }

        // Aquí "revivimos" la clase correcta según el texto
        switch (dbData.toUpperCase()) {
            case "PRESTADO":
                return new PrestadoState();
            case "DISPONIBLE":
                return new DisponibleState();
            default:
                throw new IllegalArgumentException("Estado desconocido en BD: " + dbData);
        }
    }
}