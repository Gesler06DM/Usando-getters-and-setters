package Encapsulacion;

public class Cuenta {

    private String titular;
    private double saldo;
    private int pin;

    public Cuenta(String titular, double saldo, int pin) {
        this.titular = titular;

        if (saldo >= 0) {
            this.saldo = saldo;
        } else {
            this.saldo = 0;
            System.out.println("Saldo inicial inválido");
        }

        this.pin = pin;
    }

    public void depositar(double monto) {
        if (monto > 0) {
            saldo += monto;
            System.out.println("Se depositaron Q" + monto);
        } else {
            System.out.println("El monto debe ser mayor que 0");
        }
    }

   
    public void retirar(double monto, int pinIngresado) {

        if (pinIngresado != pin) {
            System.out.println("Incorrecto ");
            return;
        }

        if (monto <= 0) {
            System.out.println("Monto inválido");
            return;
        }

        if (saldo < monto) {
            System.out.println("Saldo insuficiente");
            return;
        }

        saldo -= monto;
        System.out.println("Retiro exitoso Q" + monto );
    }

    public void mostrarSaldo() {
        System.out.println("Titular: " + titular);
        System.out.println("Saldo: Q" + saldo);
    }
}