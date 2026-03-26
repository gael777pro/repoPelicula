package com.MSPelicula.servicioPelicula.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

@Repository
public class PeliculaRepository {
    private List<String> pelicula = new ArrayList<>();

    public PeliculaRepository() {
        pelicula.add("robot salvaje");
        pelicula.add("hermano oso");
        pelicula.add("tarzan");
        pelicula.add("pinocho");
    }
    public List<String> obtenerPeliculas(){
        return pelicula;
    }
    public void agregarPelicula(String nombre){
        pelicula.add(nombre);
    }
    
    public void eliminarPelicula(String nombre){
        pelicula.remove(nombre);
    }
    
    public void modificarPelicula(String antiguo, String nuevo) {
        int index = pelicula.indexOf(antiguo);
        if (index != -1){
            pelicula.set(index, nuevo);
        }
    }
    
    public String buscarPelicula (String nombre){
        if (pelicula.contains (nombre)){
            return nombre;
        }
        return "Pelicula no encontrada";
    }
}
