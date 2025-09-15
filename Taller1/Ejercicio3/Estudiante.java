package Ejercicio3;

public class Estudiante {

    private String nombre;
    private int edad;
    private String curso;

    public Estudiante() {
        this.nombre = "Desconocido";
        this.edad = 0;
        this.curso = "No asignado";
    }


    public Estudiante(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
        this.curso = "No asignado"; 
    }

    public Estudiante(String nombre, int edad, String curso) {
        this(nombre, edad); 
        this.curso = curso; 
    }


    public void mostrarDetalles() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Curso: " + curso);
    }

    @Override
public String toString() {
    return "Estudiante [Nombre: " + nombre + ", Edad: " + edad + ", Curso: " + curso + "]";
}
}
