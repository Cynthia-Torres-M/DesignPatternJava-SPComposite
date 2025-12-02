package org.example.composite;

import java.util.ArrayList;
import java.util.List;

public class Carpeta implements FileComponent {

    private final String nombre;
    private final List<FileComponent> hijos = new ArrayList<>();

    public Carpeta(String nombre) {
        this.nombre = nombre;
    }

    public void agregar(FileComponent componente) {
        hijos.add(componente);
    }

    public void eliminar(FileComponent componente) {
        hijos.remove(componente);
    }

    @Override
    public void mostrar() {
        System.out.println("📁 Carpeta: " + nombre);
        for (FileComponent hijo : hijos) {
            System.out.print("   -> ");
            hijo.mostrar();
        }
    }
}