package Taller1.Ejercicio2;

public class Estudiante {

    String nombre;
    int edad;

    public Estudiante(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public Estudiante() {

        this("Sin nombre" , 0);
    }

    public void mostrarEstudiante() {

        System.out.println("Nombre:" + nombre);
        System.out.println("Edad:" + edad);
    }
    
}
