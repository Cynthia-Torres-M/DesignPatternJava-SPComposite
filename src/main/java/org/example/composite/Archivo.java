package org.example.composite;

public class Archivo implements FileComponent {

    private final String nombre;

    public Archivo(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void mostrar() {
        System.out.println("📄 Archivo: " + nombre);
    }
}