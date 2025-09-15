package Taller1.Ejercicio2;

public class Test {

    public static void main (String[] args) {

        Estudiante estudiante1 = new Estudiante("Juan", 20);
        Estudiante estudiante2 = new Estudiante();

        estudiante1.mostrarEstudiante();
        System.out.println();
        estudiante2.mostrarEstudiante();
    }
    
}
