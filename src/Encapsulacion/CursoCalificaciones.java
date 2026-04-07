package Encapsulacion;

public class CursoCalificaciones {

    private String nombreCurso;
    private double nota1;
    private double nota2;
    private double nota3;

    public CursoCalificaciones(String nombreCurso, double nota1, double nota2, double nota3) {

        this.nombreCurso = nombreCurso;

        
        this.nota1 = validarNota(nota1);
        this.nota2 = validarNota(nota2);
        this.nota3 = validarNota(nota3);
    }

    
    private double validarNota(double nota) {
        if (nota >= 0 && nota <= 100) {
            return nota;
        } else {
            System.out.println("Nota inválida, se asignará 0");
            return 0;
        }
    }

    public double promedio() {
        return (nota1 + nota2 + nota3) / 3;
    }

    public String estado() {
        if (promedio() >= 61) {
            return "Aprobado";
        } else {
            return "Reprobado";
        }
    }

   
    public void mostrar() {
        System.out.println("Curso: " + nombreCurso);
        System.out.println("Notas: " + nota1 + ", " + nota2 + ", " + nota3);
        System.out.println("Promedio: " + promedio());
        System.out.println("Estado: " + estado());
    }
}
