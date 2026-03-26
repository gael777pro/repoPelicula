package com.MSPelicula.servicioPelicula.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.MSPelicula.servicioPelicula.repository.PeliculaRepository;

@Service
public class PeliculaService {


private final PeliculaRepository repository;

    public PeliculaService(PeliculaRepository repository){
        this.repository = repository;
    }

    public List<String> listar(){
        return repository.obtenerPeliculas();
    }

    public String agregar(String nombre){
        if (repository.buscarPelicula(nombre) != null) {
            return "La pelicula ya existe";
        }
        repository.agregarPelicula(nombre);
        return "Pelicula agregada correctamente";
    }
    public String eliminar(String nombre){
        if (repository.buscarPelicula(nombre) == null) {
            return "Pelicula no encontrada";
        }
        repository.eliminarPelicula(nombre);
        return "Pelicula eliminada correctamente";
    }
    public String modificar(String antiguo, String nuevo){
        
        if (repository.buscarPelicula(antiguo) == null) {
            return "Pelicula no encontrada";
        }
        repository.modificarPelicula(antiguo, nuevo);
        return "Pelicula actualizada correctamente";
    }
    public String buscar(String nombre){
        String resultado = repository.buscarPelicula(nombre);
        if (resultado == null) {
            return "Película no encontrada";
        }
        return "Película encontrada: " + resultado;
    }
}
 