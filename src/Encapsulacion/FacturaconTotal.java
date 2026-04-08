package Encapsulacion;

public class FacturaconTotal {
	
    private double codigoFactura;
    private String descripcion;
    private int cantidad;
    private double precioUnitario;
	public FacturaconTotal(double codigoFactura, String descripcion, int cantidad, double precioUnitario) {
		super();
		this.codigoFactura = codigoFactura;
		this.descripcion = descripcion;
		
        if (cantidad > 0) {
            this.cantidad = cantidad;
        } else {
            this.cantidad = 1;
            System.out.println("Cantidad inválida, se asignó 1");
        }

        if (precioUnitario > 0) {
            this.precioUnitario = precioUnitario;
        } else {
            this.precioUnitario = 1;
            System.out.println("Precio inválido, se asignó 1");
        }
    }

    public double calcularTotal() {
        return cantidad * precioUnitario;
    }

    public void mostrarFactura() {
        System.out.println("Código de factura: " + codigoFactura);
        System.out.println("Descripción: " + descripcion);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Precio Unitario: Q" + precioUnitario);
        System.out.println("Total: Q" + calcularTotal());
    }
}
