package laboratorio;

import java.util.Objects;

public class Encargo {
    //Atributos
    private String idEncargo;
    private int numFotografias;
    private int precioFotografia;
    private int duracionTrabajo;

    //Constructor
    public Encargo(String idEncargo, int numFotografias, int precioFotografia, int duracionTrabajo) {
        setIdEncargo(idEncargo);
        setNumFotografias(numFotografias);
        setPrecioFotografia(precioFotografia);
        setDuracionTrabajo(duracionTrabajo);
    }

    //Getters and Setters
    public String getIdEncargo() {
        return idEncargo;
    }

    public void setIdEncargo(String idEncargo) {
        Objects.requireNonNull(idEncargo, "ERROR: El id del encargo no puede ser nulo.");
        if(idEncargo.isBlank())
            throw new IllegalArgumentException("ERROR: El id del encargo no puede estar vacío.");
        this.idEncargo = idEncargo;
    }

    public int getNumFotografias() {
        return numFotografias;
    }

    public void setNumFotografias(int numFotografias) {
        if(numFotografias < 1)
            throw new IllegalArgumentException("ERROR: El número de fotografías debe ser mayor que cero.");
        this.numFotografias = numFotografias;
    }

    public int getPrecioFotografia() {
        return precioFotografia;
    }

    public void setPrecioFotografia(int precioFotografia) {
        if(precioFotografia < 1)
            throw new IllegalArgumentException("ERROR: El precio de la fotografía debe ser mayor que cero.");
        this.precioFotografia = precioFotografia;
    }

    public int getDuracionTrabajo() {
        return duracionTrabajo;
    }

    public void setDuracionTrabajo(int duracionTrabajo) {
        if(duracionTrabajo < 1)
            throw new IllegalArgumentException("ERROR: La duración del trabajo debe ser mayor que cero.");
        this.duracionTrabajo = duracionTrabajo;
    }
}
