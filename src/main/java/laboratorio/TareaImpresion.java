package laboratorio;

import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

public class TareaImpresion implements Callable<Justificante> {
    //Atributos
    private Encargo encargo;
    private  AtomicInteger contador;
    ;

    //Constructor
    public TareaImpresion(Encargo encargo, AtomicInteger contador) {
        setEncargo(encargo);
        setContador(contador);
    }

    //Getters and Setters
    public Encargo getEncargo() {
        return encargo;
    }

    public void setEncargo(Encargo encargo) {
        Objects.requireNonNull(encargo, "ERROR: El encargo no puede ser nulo.");
        this.encargo = encargo;
    }

    public AtomicInteger getContador() {
        return contador;
    }

    public void setContador(AtomicInteger contador) {
        Objects.requireNonNull(contador, "ERROR: El contador no puede ser nulo.");
        this.contador  = contador;
    }

    @Override
    public Justificante call() throws InterruptedException {
        Objects.requireNonNull(encargo, "ERROR: El encargo no puede ser nulo.");
        Thread.sleep(500);
        int importeTotal = encargo.getNumFotografias() * encargo.getPrecioFotografia();
        Justificante justificante = new Justificante(encargo.getIdEncargo(), importeTotal, Thread.currentThread().getName());
        contador.incrementAndGet(); //incrementamos el contador después de generar el justificante por si no ha salido bien el encargo
        return justificante;
    }
}
