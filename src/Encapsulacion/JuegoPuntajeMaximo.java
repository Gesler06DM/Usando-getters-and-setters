package Encapsulacion;

public class JuegoPuntajeMaximo {

    private String nombre;
    private int puntajeActual;
    private int puntajeMaximo;

    public JuegoPuntajeMaximo(String nombre, int puntajeActual) {

        this.nombre = nombre;

        if (puntajeActual >= 0) {
            this.puntajeActual = puntajeActual;
        } else {
            this.puntajeActual = 0;
            System.out.println("Puntaje inválido, se asignó 0");
        }

        this.puntajeMaximo = this.puntajeActual;
    }

    public void actualizarPuntaje(int nuevoPuntaje) {

        if (nuevoPuntaje < 0) {
            System.out.println("El puntaje no puede ser negativo");
            return;
        }

        puntajeActual = nuevoPuntaje;

        if (nuevoPuntaje > puntajeMaximo) {
            puntajeMaximo = nuevoPuntaje;
            System.out.println("Nuevo puntaje máximo alcanzado 🎉");
        }
    }

    public void mostrar() {
        System.out.println("Jugador: " + nombre);
        System.out.println("Puntaje actual: " + puntajeActual);
        System.out.println("Puntaje máximo: " + puntajeMaximo);
    }
}
