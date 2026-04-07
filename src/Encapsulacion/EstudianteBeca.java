package Encapsulacion;

public class EstudianteBeca {

    private String carnet;
    private String nombre;
    private double promedio;

    public EstudianteBeca(String carnet, String nombre, double promedio) {

        this.carnet = carnet;
        this.nombre = nombre;

        
        if (promedio >= 0 && promedio <= 100) {
            this.promedio = promedio;
        } else {
            this.promedio = 0;
            System.out.println("Promedio inválido, se asignó 0");
        }
    }

    
    public boolean esBecado() {
        return promedio >= 85;
    }

   
    public void mostrar() {
        System.out.println("Carnet: " + carnet);
        System.out.println("Nombre: " + nombre);
        System.out.println("Promedio: " + promedio);

        if (esBecado()) {
            System.out.println("Estado: Becado ");
        } else {
            System.out.println("Estado: No becado");
        }
    }
}