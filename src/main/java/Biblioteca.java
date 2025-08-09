

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
/**
 *
 * @author señor CPU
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

    public void agregar(T item) {
        coleccion.add(item);
    }

    public void eliminar(T item) {
        coleccion.remove(item);
    }

    public boolean buscar(T item) {
        return coleccion.contains(item);
    }

    public void mostrar() {
        for (T item : coleccion) {
            System.out.println(item);
        }
    }

    public Collection<T> obtenerColeccion() {
        return coleccion;
    }

    public static <E> void imprimirElementos(Collection<E> elementos) {
        System.out.println("📚 Elementos en la colección:");
        for (E e : elementos) {
            System.out.println(e);
        }
    }
}

