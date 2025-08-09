/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */



/**
 *
 * @author señor CPU
 */

 public class Principal {
 public static void main(String[] args) {

       Biblioteca<Libro> libros = new Biblioteca<>(true);
       Biblioteca<Revista> revistas = new Biblioteca<>(false);
       Biblioteca<DVD> dvds = new Biblioteca<>(true);
       Biblioteca<Tesis> tesis = new Biblioteca<>(false);

        libros.agregar(new Libro("1984", "George Orwell"));
        libros.agregar(new Libro("El Principito", "Antoine de Saint-Exupéry"));

        revistas.agregar(new Revista("Science", 300));
        revistas.agregar(new Revista("Nature", 450));

        dvds.agregar(new DVD("Matrix", 1999));
        dvds.agregar(new DVD("Inception", 2010));

        tesis.agregar(new Tesis("Inteligencia Artificial", "Laura Pérez"));
        tesis.agregar(new Tesis("Redes Neuronales", "Carlos Gómez"));

        System.out.println("=== Libros ===");
        libros.mostrar();

        System.out.println("=== Revistas ===");
        revistas.mostrar();

        System.out.println("=== DVDs ===");
        dvds.mostrar();

        System.out.println("=== Tesis ===");
        tesis.mostrar();

        libros.eliminar(new Libro("1984", "George Orwell"));
        System.out.println("Después de eliminar un libro:");
        libros.mostrar();

        System.out.println("¿Existe 'El Principito'? " + libros.buscar(new Libro("El Principito", "Antoine de Saint-Exupéry")));

        Biblioteca.imprimirElementos(tesis.obtenerColeccion());
    }
 }



