package taquillas;

import java.util.Objects;

public class Cliente {

    //Atributos
    private String nombre;
    private int numEntradas;

    //Constructor
    public Cliente(String nombre, int numEntradas) {
        setNombre(nombre);
        setNumEntradas(numEntradas);
    }

    // Getters and Setters(validados)
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        Objects.requireNonNull(nombre, "ERROR: El nombre no puede ser nulo.");
        if( nombre.isBlank())
            throw new IllegalArgumentException("ERROR: El nombre no puede estar vacío");
        this.nombre = nombre;
    }

    public int getNumEntradas() {
        return numEntradas;
    }

    public void setNumEntradas(int numEntradas) {
        if(numEntradas < 1)
            throw new IllegalArgumentException("ERROR: El número de entradas debe ser mayor que cero.");
        this.numEntradas = numEntradas;
    }
}