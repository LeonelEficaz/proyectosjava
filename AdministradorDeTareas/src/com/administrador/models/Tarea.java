package com.administrador.models;

public class Tarea {
    private final String nombre;
    private boolean completada;

    // Constructor
    public Tarea(String nombre) {
        this.nombre = nombre;
        this.completada = false;  // Inicialmente no está completada
    }

    // Métodos de acceso
    public String getNombre() {
        return nombre;
    }

    public boolean isCompletada() {
        return completada;
    }

    public void marcarComoCompletada() {
        this.completada = true;
    }

    @Override
    public String toString() {
        return (completada ? "[Completada] " : "[Pendiente] ") + nombre;
    }
}
