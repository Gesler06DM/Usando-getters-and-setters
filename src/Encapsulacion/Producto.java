package Encapsulacion;

public class Producto {

    private int codigo;
    private String nombre;
    private double precio;
    private int stock;

    public Producto(int codigo, String nombre, double precio, int stock) {
        this.codigo = codigo;
        this.nombre = nombre;

        if (precio > 0) {
            this.precio = precio;
        } else {
            this.precio = 1;
            System.out.println("Error: el precio debe ser mayor que 0");
        }

        if (stock >= 0) {
            this.stock = stock;
        } else {
            this.stock = 0;
            System.out.println("Error: el stock no puede ser negativo");
        }
    }

    public void aplicarDescuento(double porcentaje) {
        precio = precio - (precio * porcentaje / 100);
    }

    public void vender(int cantidad) {

        if (cantidad <= 0) {
            System.out.println("Cantidad inválida");
        } 
        else if (cantidad <= stock) {
            stock = stock - cantidad;
            System.out.println("Venta realizada. Stock restante: " + stock);
        } 
        else {
            System.out.println("No hay suficiente stock");
        }

    }

    public void mostrar() {
        System.out.println("Codigo: " + codigo);
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: Q" + precio);
        System.out.println("Stock: " + stock);
    }

}