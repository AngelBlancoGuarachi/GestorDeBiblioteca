/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestordebiblioca;

/**
 *
 * @author WHITE
 */
public class Audiolibro {
    private String titulo;
    private String narrador;

    public Audiolibro(String titulo, String narrador) {
        this.titulo = titulo;
        this.narrador = narrador;
    }

    @Override
    public String toString() {
        return "sudiolibro: " + titulo + "  narrado por: " + narrador;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Audiolibro a) {
            return this.titulo.equalsIgnoreCase(a.titulo)
                && this.narrador.equalsIgnoreCase(a.narrador);
        }
        return false;
    }
}

    

