package taquillas;

import java.util.ArrayList;
import java.util.List;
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
        //  Validamos que cliente no sea nulo y que  taquilla no sea nula ni en blanco
        if(cliente == null)
            throw new NullPointerException("ERROR: El cliente no puede ser nulo.");
        if(taquilla == null || taquilla.trim().isEmpty())
            throw new IllegalArgumentException("ERROR: La taquilla no puede ser nula ni en blanco.");

        //Cerramos el lock para que no se pueda vender entradas a la vez desde varios hilos; esto es una sección crítica
        lock.lock();
        try {
            List<Entrada> entradasVenta = new ArrayList<>(); // lista de entradas de ESTA venta
            int localidadesRestantes = aforoInicial - entradasVendidas.size(); //localidades que quedan

            if(cliente.getNumEntradas() > localidadesRestantes)
                return entradasVenta;

            for (int i = 0; i < cliente.getNumEntradas(); i++) {
                int numEntrada = entradasVendidas.size() + 1; //número de la entrada que se va a crear
                Entrada entrada = new Entrada(numEntrada, cliente.getNombre(), taquilla); // se crea la entrada con el número de entrada, el nombre del cliente y el nombre de la taquilla
                entradasVendidas.add(entrada); // se añade la entrada a la lista de entradas VENDIDAS del concierto
                entradasVenta.add(entrada); // se añade la entrada a la lista de entradas de ESTA VENTA
            }

            return entradasVenta; //devolvemos las entradas de etsa venta
        } finally {
            lock.unlock();
        }
    }

    //Informe para el main
}
