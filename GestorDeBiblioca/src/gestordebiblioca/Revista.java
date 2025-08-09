/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestordebiblioca;

/**
 *
 * @author WHITE
 */
public class Revista {
    private String nombre;
    private int numero;

    public Revista(String nombre, int numero) {
        this.nombre = nombre;
        this.numero = numero;
    }

    @Override
    public String toString() {
        return "Revista: " + nombre + " - Nº" + numero;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Revista r) {
            return this.nombre.equalsIgnoreCase(r.nombre)
                && this.numero == r.numero;
        }
        return false;
    }
}

    

