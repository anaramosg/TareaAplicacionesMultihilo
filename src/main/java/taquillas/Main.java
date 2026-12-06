package taquillas;

import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.Queue;

public class Main {
    // Clase 1: hilo que extiende Thread
    public static class HiloTaquilla extends Thread {
        private Taquilla taquilla;

        public HiloTaquilla(Taquilla taquilla) {
            setTaquilla(taquilla);
        }

        public void setTaquilla(Taquilla taquilla) {
            Objects.requireNonNull(taquilla, "ERROR: La taquilla no puede ser nula.");
            this.taquilla = taquilla;
        }

        @Override
        public void run() {
            taquilla.atenderCola();
        }
    }

    public static class TareaTaquilla implements Runnable {
        // lo mismo: atributo, constructor y run()
        private Taquilla taquilla;

        public TareaTaquilla(Taquilla taquilla) {
            setTaquilla(taquilla);
        }

        public void setTaquilla(Taquilla taquilla) {
            Objects.requireNonNull(taquilla, "ERROR: La taquilla no puede ser nula.");
            this.taquilla = taquilla;
        }

        @Override
        public void run() {
            taquilla.atenderCola();
        }
    }

    public static void main(String[] args) {

        Concierto concierto = new Concierto(10); //aforo inicial de 10 entradas
        //Colas de clientes para cada taquilla
        Queue<Cliente> cola1 = new LinkedList<>();
        cola1.add(new Cliente("Cliente 1", 2));
        cola1.add(new Cliente("Cliente 2", 1));
        Queue<Cliente> cola2 = new LinkedList<>();
//        cola2.add(new Cliente("Cliente 3", 3));
        cola2.add(new Cliente("Cliente 4", 1));
        cola2.add(new Cliente("Cliente 5", 1));
        cola2.add(new Cliente("Cliente 6", 1));
        Queue<Cliente> cola3 = new LinkedList<>();
        cola3.add(new Cliente ("Cliente 7", 2));

        //Creación de las tres taquillas
        Taquilla taquilla1 = new Taquilla("Madrid", cola1, concierto);
        Taquilla taquilla2 = new Taquilla("Almería", cola2, concierto);
        Taquilla taquilla3 = new Taquilla("Balanegra", cola3, concierto);

        Thread hilo1 = new HiloTaquilla(taquilla1);
        hilo1.setName("Taquilla 1 (Thread)");
        Thread hilo2 = new Thread(new TareaTaquilla(taquilla2));
        hilo2.setName("Taquilla 2 (Runnable)");

        Runnable runnable = () -> {
            taquilla3.atenderCola();
        };
        Thread hilo3 = new Thread(runnable);
        hilo3.setName("Taquilla 3 (Lambda)");

        hilo1.start();
        hilo2.start();
        hilo3.start();

        try {
            hilo1.join();
            hilo2.join();
            hilo3.join();
        } catch (InterruptedException e) {
            System.err.println("ERROR: El hilo fue interrumpido.");
            Thread.currentThread().interrupt(); //restaura la interrupción
        }

        // 7. Informe
        System.out.println("Informe de la atención en las taquillas:");
        List<Entrada> entradasVendidas = concierto.getEntradasVendidas();

        for (Entrada entrada : entradasVendidas) {
            // muestra: número de entrada, nombre del cliente y taquilla
            System.out.println("Entrada " + entrada.getIdEntrada() + ": Cliente " + entrada.getNombreCliente() + ", Taquilla " + entrada.getNombreTaquilla());
        }
        System.out.println();
        System.out.println("Total de entradas vendidas: " + entradasVendidas.size());
        System.out.println("Total de localidades restantes: " + (concierto.getAforoInicial() - entradasVendidas.size()));
    }
}
