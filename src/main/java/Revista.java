/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author señor CPU
 */

public class Revista {
    


    private String nombre;
    private int edicion;

    public Revista(String nombre, int edicion) {
        this.nombre = nombre;
        this.edicion = edicion;
    }

    @Override
    public String toString() {
        return "Revista: " + nombre + " - Edición " + edicion;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Revista)) return false;
        Revista otra = (Revista) obj;
        return nombre.equalsIgnoreCase(otra.nombre) && edicion == otra.edicion;
    }

    @Override
    public int hashCode() {
        return nombre.toLowerCase().hashCode() + edicion;
    }
}

