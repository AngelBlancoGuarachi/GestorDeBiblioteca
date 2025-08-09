/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestordebiblioca;
import java.util.*;
/**
 *
 * @author WHITE
 */
public class Biblioteca<T> {
    private Collection<T> coleccion;

    public Biblioteca(boolean usarArrayList) {
   
        if (usarArrayList) {
          
            coleccion = new ArrayList<>();
        } else {
           
            coleccion = new LinkedList<>();
        }
    }

    public void agregar(T elemento) {
        coleccion.add(elemento);
    }

    public void eliminar(T elemento) {
        coleccion.remove(elemento);
    }

    public boolean buscar(T elemento) {
        return coleccion.contains(elemento);
    }

    public void mostrar() {
        for (T elem : coleccion) {
    
            System.out.println(elem);
        }
    }

    public Collection<T> obtenerColeccion() {
        return coleccion;
    }

    public static <E> void imprimirElementos(Collection<E> coleccion) {
        
        System.out.println("elementos:");
        for (E e : coleccion) {
            System.out.println(e);
        }
    }
}


    

