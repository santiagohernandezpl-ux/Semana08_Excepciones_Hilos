package org.example;

public class Cajero implements Runnable {
    private final CuentaBancaria cuenta;
    private final double montoARetirar;

    public Cajero(CuentaBancaria cuenta, double montoARetirar) {
        this.cuenta = cuenta;
        this.montoARetirar = montoARetirar;
    }

    @Override
    public void run() {
        try {
            String nombreHilo = Thread.currentThread().getName();
            System.out.println(nombreHilo + " intenta retirar: " + montoARetirar);
            cuenta.retirar(montoARetirar);
            System.out.println(nombreHilo + " realizó un retiro de: " + montoARetirar);
            System.out.println(nombreHilo + " - Saldo restante: " + cuenta.getSaldo());
        } catch (SaldoInsuficienteException e) {
            System.out.println(Thread.currentThread().getName() + ": " + e.getMessage());
        }
    }
}
