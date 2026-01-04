package com.miaplicacion.BibliotecaAPI.controller;
import com.miaplicacion.BibliotecaAPI.model.Libros;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class BibliotecaController {
    //Lista para los libros
    private List<Libros> listaLibros = new ArrayList<>();
    public BibliotecaController() {
        //Agregar libros
        listaLibros.add(new Libros("1", "978-3-16-148410-0", "Cien Años de Soledad", "Gabriel García Márquez", "1980", true));
        listaLibros.add(new Libros("2", "978-0-14-044913-6", "Crimen y Castigo", "Fiódor Dostoyevski", "1866", true));
        listaLibros.add(new Libros("3", "978-0-7432-7356-5", "El Código Da Vinci", "Dan Brown", "2003", false));
        listaLibros.add(new Libros ("4", "978-0-452-28423-4", "1984", "George Orwell", "1949", true));

    }
    @GetMapping("/libros")
    public List<Libros> obtenerLibros() {
        return listaLibros;
    }
    @GetMapping("/libros/{id}")
    public Libros obtenerLibroPorId(@PathVariable String id) {
        for (Libros libro : listaLibros) {
            if (libro.getId().equals(id)) {
                return libro;
            }
        }
       throw new ResponseStatusException(
               HttpStatus.NOT_FOUND, "Libro no encontrado");

    }
    @GetMapping("libros/buscar")
    public List<Libros> buscarLibros(
    @RequestParam String autor,
    @RequestParam (required = false) String anioPublicacion
    ){
        List<Libros> resultados = new ArrayList<>();
        for (Libros libro : listaLibros) {
            boolean autorIgual = libro.getAutor().equalsIgnoreCase(autor);
            boolean anioIgual=true;
            if(anioPublicacion!=null){
                anioIgual=libro.getAnioPublicacion().equals(anioPublicacion);
            }
            if(autorIgual && anioIgual){
                resultados.add(libro);
            }
        }
    if(resultados.isEmpty()){
        throw new ResponseStatusException(
                HttpStatus.NOT_FOUND,"No se encontraron los libros"
        );
    }
    return resultados;
    }
    @PostMapping("/nuevoLibro")
    public ResponseEntity<Libros> agregarLibro(@RequestBody Libros nuevoLibro){
        listaLibros.add(nuevoLibro);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(nuevoLibro);
    }
}
