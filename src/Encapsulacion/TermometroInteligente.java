package Encapsulacion;

public class TermometroInteligente {

    private double celsius;

   
    public void setCelsius(double temperatura) {

        if (temperatura >= -273.15) {
            this.celsius = temperatura;
        } else {
            System.out.println("Error: no puede ser menor al cero absoluto (-273.15°C)");
            this.celsius = -273.15;
        }
    }

    
    public double getFahrenheit() {
        return (celsius * 9/5) + 32;
    }

    
    public void mostrar() {
        System.out.println("Temperatura en Celsius: " + celsius + "°C");
        System.out.println("Temperatura en Fahrenheit: " + getFahrenheit() + "°F");
    }
}