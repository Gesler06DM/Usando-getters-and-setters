package Encapsulacion;

public class Main {

	public static void main(String[] args) {
        ejercicio1();
        ejercicio2();
        ejercicio3();
        ejercicio4();
        ejercicio5();
        ejercicio6();
        ejercicio7();
        ejercicio8();
     
    }

    public static void ejercicio1() {
        System.out.println(" Ejercicio 1 Persona");

        Persona per1 = new Persona("Gesler", "Duque", 19);
        Persona per2 = new Persona("Daniel", "Medina", 18);
        Persona per3 = new Persona("Lucia", "Martinez", -20);

        System.out.println("\nPersona 1:");
        per1.mostrar();

        System.out.println("\nPersona 2:");
        per2.mostrar();

        System.out.println("\nPersona 3:");
        per3.mostrar();

        System.out.println();
    }
    public static void ejercicio2() {

        System.out.println("Ejercicio 2 Curso");

        CursoCalificaciones curso1 = new CursoCalificaciones("Programacion", 80, 70, 90);
        CursoCalificaciones curso2 = new CursoCalificaciones("Matematica", 50, 40, 30);
        CursoCalificaciones curso3 = new CursoCalificaciones("Fisica", 100, -20, 85); 

        System.out.println("\nCurso 1:");
        curso1.mostrar();

        System.out.println("\nCurso 2:");
        curso2.mostrar();

        System.out.println("\nCurso 3:");
        curso3.mostrar();

        System.out.println();
    }


    public static void ejercicio3() {
        System.out.println("Ejercicio 3 Producto");

        Producto prod1 = new Producto(1, "Cama imperial", 1200,10);
        Producto prod2 = new Producto(2, "Refrigerador", 8000,25);

        System.out.println("\nProducto 1 antes del descuento:");
        prod1.mostrar();

        System.out.println("\nProducto 2 antes del descuento:");
        prod2.mostrar();

        prod1.aplicarDescuento(10);
        prod2.aplicarDescuento(20);

        System.out.println("\nProducto 1 despues del 10% de descuento:");
        prod1.mostrar();

        System.out.println("\nProducto 2 despues del 20% de descuento:");
        prod2.mostrar();

        System.out.println();
    }

    public static void ejercicio4() {

        System.out.println("Ejercicio 4 cuenta");

        Cuenta cuenta1 = new Cuenta("Maria Lopez", 1000, 1234);

        cuenta1.depositar(500);

        cuenta1.retirar(300, 1234);

        cuenta1.retirar(200, 1111);

        cuenta1.retirar(1500, 1234);

        cuenta1.depositar(200);

        System.out.println();
        cuenta1.mostrarSaldo();
        System.out.println();
    }
    public static void ejercicio5() {

        System.out.println("Ejercicio 5 Estudiante y Beca");

        EstudianteBeca est1 = new EstudianteBeca("2024001", "Carlos Perez", 90);
        EstudianteBeca est2 = new EstudianteBeca("2024002", "Ana Lopez", 70);
        EstudianteBeca est3 = new EstudianteBeca("2024003", "Luis Gomez", 120); // inválido

        System.out.println("\nEstudiante 1:");
        est1.mostrar();

        System.out.println("\nEstudiante 2:");
        est2.mostrar();

        System.out.println("\nEstudiante 3:");
        est3.mostrar();

        System.out.println();
    }
    
    public static void ejercicio6() {

        System.out.println("Ejercicio 6 Termómetro Inteligente");

        TermometroInteligente t1 = new TermometroInteligente();
        TermometroInteligente t2 = new TermometroInteligente();
      
        t1.setCelsius(25);
        t2.setCelsius(-300);

        System.out.println("\nTermómetro 1:");
        t1.mostrar();

        System.out.println("\nTermómetro 2:");
        t2.mostrar();

        System.out.println();
    }    
    public static void ejercicio7() {

        System.out.println("Ejercicio 7 Reloj con Formato");

        RelojconFormato r1 = new RelojconFormato();
        RelojconFormato r2 = new RelojconFormato();

        r1.setHora(14);
        r1.setMinuto(30);
        r1.setSegundo(45);

        r2.setHora(25);
        r2.setMinuto(70);
        r2.setSegundo(-5);

        System.out.println("\nReloj 1:");
        System.out.println(r1.mostrarHora());

        System.out.println("\nReloj 2:");
        System.out.println(r2.mostrarHora());

        System.out.println();
    }

    public static void ejercicio8() {

        System.out.println("Ejercicio 8 Contacto con Teléfono");

        ContactoTelefono c1 = new ContactoTelefono("Juan Perez", "12345678", "juan@gmail.com");
        ContactoTelefono c2 = new ContactoTelefono("Maria Lopez", "1234", "maria.gmail.com");

        System.out.println("\nContacto 1:");
        c1.mostrarContacto();

        System.out.println("\nContacto 2:");
        c2.mostrarContacto();

        System.out.println();
    }
   }