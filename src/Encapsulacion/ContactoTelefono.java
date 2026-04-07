package Encapsulacion;

public class ContactoTelefono {

    private String nombre;
    private String telefono;
    private String email;

    public ContactoTelefono(String nombre, String telefono, String email) {

        this.nombre = nombre;

        // Validar teléfono (exactamente 8 dígitos)
        if (telefono.length() == 8 && telefono.matches("\\d+")) {
            this.telefono = telefono;
        } else {
            this.telefono = "00000000";
            System.out.println("Teléfono inválido, debe tener 8 dígitos");
        }

        // Validar email (debe contener @)
        if (email.contains("@")) {
            this.email = email;
        } else {
            this.email = "correo@invalido.com";
            System.out.println("Email inválido, debe contener @");
        }
    }

    public void mostrarContacto() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Teléfono: " + telefono);
        System.out.println("Email: " + email);
    }
}