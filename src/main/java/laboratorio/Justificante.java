package laboratorio;

import java.util.Objects;

public class Justificante {

    //Atributos
    private String idEncargo;
    private int importeTotal;
    private String hiloImpresion;

    //Constructor
    public Justificante(String idEncargo, int importeTotal, String hiloImpresion) {
        setIdEncargo(idEncargo);
        setImporteTotal(importeTotal);
        setHiloImpresion(hiloImpresion);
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

    public int getImporteTotal() {
        return importeTotal;
    }

    public void setImporteTotal(int importeTotal) {
        if(importeTotal < 1)
            throw new IllegalArgumentException("ERROR: El importe total debe ser mayor que cero.");
        this.importeTotal = importeTotal;
    }

    public String getHiloImpresion() {
        return hiloImpresion;
    }

    public void setHiloImpresion(String hiloImpresion) {
        Objects.requireNonNull(hiloImpresion, "ERROR: El hilo de impresión no puede ser nulo.");
        if(hiloImpresion.isBlank())
            throw new IllegalArgumentException("ERROR: El hilo de impresión no puede estar vacío.");
        this.hiloImpresion = hiloImpresion;
    }
}
