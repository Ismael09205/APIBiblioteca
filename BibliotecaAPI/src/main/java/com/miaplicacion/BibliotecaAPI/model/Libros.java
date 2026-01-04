package com.miaplicacion.BibliotecaAPI.model;
import lombok.Data;

import java.util.Date;
@Data
public class Libros {
    private String id;
    private String isbn;
    private String titulo;
    private String autor;
    private String anioPublicacion;
    private boolean disponible;
    public Libros(String id, String isbn, String titulo, String autor, String anio, boolean disponible) {
        this.id = id;
        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        this.anioPublicacion = anio;
        this.disponible = disponible;
    }
}
