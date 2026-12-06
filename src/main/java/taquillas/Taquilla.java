package taquillas;

import java.util.List;
import java.util.Objects;
import java.util.Queue;

public class Taquilla {

    //Atributos
    private  String nombre;
    private Queue<Cliente> cola;
    private Concierto refConcierto;
    //Constructor
    public Taquilla (String nombre, Queue<Cliente> cola, Concierto refConcierto) {
        setNombre(nombre);
        setCola(cola);
        setRefConcierto(refConcierto);
    }

    //Getters and Setters(validados)
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        Objects.requireNonNull(nombre, "ERROR: El nombre de la taquilla no puede ser nulo.");
        if(nombre.isBlank())
            throw new IllegalArgumentException("ERROR: El nombre de la taquilla no puede estar vacío.");
        this.nombre = nombre;
    }

    public Queue<Cliente> getCola() {
        return cola;
    }

    public void setCola(Queue<Cliente> cola) {
        Objects.requireNonNull(cola, "ERROR: La cola de clientes no puede ser nula.");
        this.cola = cola;
    }

    public Concierto getRefConcierto() {
        return refConcierto;
    }

    public void setRefConcierto(Concierto refConcierto) {
        Objects.requireNonNull(refConcierto, "ERROR: La referencia al concierto no puede ser nula.");
        this.refConcierto = refConcierto;
    }

    //Métodos
    public void atenderCola() {
        Cliente cliente;
        while ((cliente = cola.poll()) != null) {
            //Muestra hilo, cliente y entradas que pide
            String nombreHilo = Thread.currentThread().getName();
            System.out.println("[" + nombreHilo + "] Atendiendo a " + cliente.getNombre() + ", que solicita " + cliente.getNumEntradas() + " entradas.");

            try {
                Thread.sleep(100); // simulación del tiempo de atención en taquilla a un cliente
            } catch (InterruptedException e) {
                // tratamiento de la interrupción
                System.err.println("ERROR: La atención de la taquilla ha sido interrumpida.");
                Thread.currentThread().interrupt(); //interrumpir el hilo
                return; // Salir del método si se interrumpe el hilo, para que no siga intentando vender entradas
            }

            List<Entrada> entradas = refConcierto.venderEntradas(cliente, nombre); // vende y guarda la lista de entradas vendidas
            // Resultado según la lista está vacía o no
            if(entradas.isEmpty()){
                System.out.println("[" + nombreHilo + "] No se han podido vender entradas a " + cliente.getNombre() + " porque no hay suficientes localidades disponibles.");
            } else {
                for(Entrada entrada : entradas){
                    System.out.println("[" + nombreHilo + "] Se ha vendido la entrada número " + entrada.getIdEntrada() + " a " + entrada.getNombreCliente() + " en la taquilla " + entrada.getNombreTaquilla() + ".");
                }
            }
        }
    }
}
