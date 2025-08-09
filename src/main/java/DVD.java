/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author señor CPU
 */
public class DVD {
    private String titulo;
    private int año;

    public DVD(String titulo, int año) {
        this.titulo = titulo;
        this.año = año;
    }

    @Override
    public String toString() {
        return "DVD: " + titulo + " (" + año + ")";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof DVD)) return false;
        DVD otro = (DVD) obj;
        return titulo.equalsIgnoreCase(otro.titulo) && año == otro.año;
    }

    @Override
    public int hashCode() {
        return titulo.toLowerCase().hashCode() + año;
    }
}

