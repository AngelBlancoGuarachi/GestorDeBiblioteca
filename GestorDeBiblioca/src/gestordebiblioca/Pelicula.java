/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestordebiblioca;

/**
 *
 * @author WHITE
 */
public class Pelicula {
    private String titulo;
    private String director;

    public Pelicula(String titulo, String director) {
        this.titulo = titulo;
        this.director = director;
    }

    @Override
    public String toString() {
        return "Película: " + titulo + " - Dir: " + director;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Pelicula p) {
            return this.titulo.equalsIgnoreCase(p.titulo)
                && this.director.equalsIgnoreCase(p.director);
        }
        return false;
    }
}

    

