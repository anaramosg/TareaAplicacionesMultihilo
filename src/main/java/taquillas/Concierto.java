package taquillas;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Concierto {

    //Atributos
    private int aforoInicial;
    private List<Entrada> entradasVendidas;
    private final Lock lock = new ReentrantLock();

    //Constructor
    public Concierto(int aforoInicial) {
        setAforoInicial(aforoInicial);
        entradasVendidas = new ArrayList<>();
    }

    //Getters and Setters
    public int getAforoInicial() {
        return aforoInicial;
    }

    public void setAforoInicial(int aforoInicial) {
        if(aforoInicial < 1)
            throw new IllegalArgumentException("ERROR: El aforo inicial debe ser mayor que cero.");
        this.aforoInicial = aforoInicial;
    }

    //Métodos
    public List<Entrada> venderEntradas(Cliente cliente, String taquilla){
        //Validamos que cliente no sea nulo y que taquilla no sea nula ni en blanco
        if(cliente == null)
            throw new NullPointerException("ERROR: El cliente no puede ser nulo.");
        Objects.requireNonNull(taquilla, "ERROR: El nombre de la taquilla no puede ser nulo.");
        if (taquilla.isBlank())
            throw new IllegalArgumentException("ERROR: El nombre de la taquilla no puede estar vacío.");

        //Cerramos el lock para que no se pueda vender entradas a la vez desde varios hilos; esto es una sección crítica
        lock.lock();
        try {
            List<Entrada> entradasVenta = new ArrayList<>(); //lista de entradas de ESTA venta
            int localidadesRestantes = getLocalidadesRestantes();

            if(cliente.getNumEntradas() > localidadesRestantes)
                return entradasVenta;

            for (int i = 0; i < cliente.getNumEntradas(); i++) {
                int numEntrada = entradasVendidas.size() + 1; //número de la entrada que se va a crear
                Entrada entrada = new Entrada(numEntrada, cliente.getNombre(), taquilla); //se crea la entrada con el número de entrada, el nombre del cliente y el nombre de la taquilla
                entradasVendidas.add(entrada); //se añade la entrada a la lista de entradas VENDIDAS del concierto
                entradasVenta.add(entrada); //se añade la entrada a la lista de entradas de ESTA VENTA
            }

            return entradasVenta; //devolvemos las entradas de esa venta
        } finally {
            lock.unlock();
        }
    }

    //Informe para el main
    public List<Entrada> getEntradasVendidas() {
        return new ArrayList<>(entradasVendidas); //devolvemos una copia de la lista de entradas vendidas para evitar modificaciones externas
    }

    public int getLocalidadesRestantes() {
        return aforoInicial - entradasVendidas.size(); //localidades que quedan
    }
}
