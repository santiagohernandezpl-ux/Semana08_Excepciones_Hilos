package org.example;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        CuentaBancaria cuenta = new CuentaBancaria(1000.0); // Saldo inicial de 1000
        System.out.println("Saldo inicial: " + cuenta.getSaldo());

        // Crear tres hilos con diferentes cajeros
        Thread cajero1 = new Thread(new Cajero(cuenta, 300.0), "Cajero-1");
        Thread cajero2 = new Thread(new Cajero(cuenta, 500.0), "Cajero-2");
        Thread cajero3 = new Thread(new Cajero(cuenta, 400.0), "Cajero-3");

        // Iniciar los hilos
        cajero1.start();
        cajero2.start();
        cajero3.start();

        // Esperar a que todos los hilos terminen
        cajero1.join();
        cajero2.join();
        cajero3.join();

        System.out.println("\nOperaciones completadas");
        System.out.println("Saldo final: " + cuenta.getSaldo());
    }
}
