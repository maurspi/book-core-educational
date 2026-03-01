package com.maurspi.book_core.api.csv;

import com.opencsv.bean.CsvBindByName;

import lombok.Data;

@Data
public class LibroCsvDTO {
    @CsvBindByName(column = "isbn", required =true)
    private String isbn;
    @CsvBindByName(column = "titulo", required =true)
    private String titulo;
    @CsvBindByName(column = "autor", required =true)
    private String autor;
    @CsvBindByName(column = "editorial", required =true)
    private String editorial;
}
