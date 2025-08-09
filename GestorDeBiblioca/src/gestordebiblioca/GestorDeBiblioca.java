/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gestordebiblioca;

/**
 *
 * @author WHITE
 */
public class GestorDeBiblioca {
    public static void main(String[] args) {
        Biblioteca<Pelicula> bibliotecaPeliculas = new Biblioteca<>(true);

        Biblioteca<Audiolibro> bibliotecaAudiolibros = new Biblioteca<>(false);

        Pelicula p1 = new Pelicula("IT", "Stephen King");
        Pelicula p2 = new Pelicula("Interstellar", "Christopher Nolan");

        Audiolibro a1 = new Audiolibro("El Principito", "Mario Vargas");
        Audiolibro a2 = new Audiolibro("1984", "Juan Pérez");

        bibliotecaPeliculas.agregar(p1);
        bibliotecaPeliculas.agregar(p2);

        bibliotecaAudiolibros.agregar(a1);
        bibliotecaAudiolibros.agregar(a2);

        System.out.println(" Peliculas ");
        bibliotecaPeliculas.mostrar();

        System.out.println(" audiolibros ");
        bibliotecaAudiolibros.mostrar();
       
        bibliotecaPeliculas.eliminar(p2);
        System.out.println("despues de eliminar una pelicula :");
        bibliotecaPeliculas.mostrar();

        System.out.println("existe 'IT'? " + bibliotecaPeliculas.buscar(p1));

        Biblioteca.imprimirElementos(bibliotecaAudiolibros.obtenerColeccion());
             // TODO code application logic here
    }
}

   
