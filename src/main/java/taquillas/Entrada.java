package taquillas;

import java.util.Objects;

public class Entrada {

    //Atributos
    private int idEntrada;
    private String nombreCliente;
    private String nombreTaquilla;

    //Constructor
    public Entrada(int idEntrada, String nombreCliente, String nombreTaquilla) {
        setIdEntrada(idEntrada);
        setNombreCliente(nombreCliente);
        setNombreTaquilla(nombreTaquilla);
    }

    //Getters and Setter(validados)
    public int getIdEntrada() {
        return idEntrada;
    }

    public void setIdEntrada(int idEntrada) {
        if(idEntrada < 1)
            throw new IllegalArgumentException("ERROR: El número de la entrada debe ser mayor que cero.");
        this.idEntrada = idEntrada;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        Objects.requireNonNull(nombreCliente, "ERROR: El nombre del cliente no puede ser nulo.");
        if(nombreCliente.isBlank())
            throw new IllegalArgumentException("ERROR: El nombre del cliente no puede estar vacío.");
        this.nombreCliente = nombreCliente;
    }

    public String getNombreTaquilla() {
        return nombreTaquilla;
    }

    public void setNombreTaquilla(String nombreTaquilla) {
        Objects.requireNonNull(nombreTaquilla, "ERROR: El nombre de la taquilla no puede ser nulo.");
        if(nombreTaquilla.isBlank())
            throw new IllegalArgumentException("ERROR: El nombre de la taquilla no puede estar vacío.");
        this.nombreTaquilla = nombreTaquilla;
    }
}
