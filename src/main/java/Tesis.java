/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author señor CPU
 */
public class Tesis {
    private String tema;
    private String autor;

    public Tesis(String tema, String autor) {
        this.tema = tema;
        this.autor = autor;
    }

    @Override
    public String toString() {
        return "Tesis: " + tema + " - Autor: " + autor;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Tesis)) return false;
        Tesis otra = (Tesis) obj;
        return tema.equalsIgnoreCase(otra.tema) && autor.equalsIgnoreCase(otra.autor);
    }

    @Override
    public int hashCode() {
        return tema.toLowerCase().hashCode() + autor.toLowerCase().hashCode();
    }
}

