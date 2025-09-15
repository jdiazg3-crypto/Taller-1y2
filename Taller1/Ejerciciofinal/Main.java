package Ejerciciofinal;

import java.util.Scanner;
import Ejercicio1.*;
import Ejercicio2.*;
import Ejercicio3.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese datos para un libro:");
        System.out.print("Título: ");
        String titulo = sc.nextLine();
        System.out.print("Autor: ");
        String autor = sc.nextLine();
        System.out.print("Número de páginas: ");
        int paginas = sc.nextInt();
        sc.nextLine(); 
        Libro libro = new Libro(titulo, autor, paginas);

     
        System.out.println("Ingrese datos para una cuenta bancaria:");
        System.out.print("Número de cuenta: ");
        String numeroCuenta = sc.nextLine();
        System.out.print("Tipo de cuenta: ");
        String tipoCuenta = sc.nextLine();
        System.out.print("Saldo inicial: ");
        double saldo = sc.nextDouble();
        sc.nextLine(); 
        CuentaBancaria cuenta = new CuentaBancaria(numeroCuenta, saldo, tipoCuenta);


        System.out.println("Ingrese datos para un estudiante:");
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Edad: ");
        int edad = sc.nextInt();
        sc.nextLine(); 
        System.out.print("Curso: ");
        String curso = sc.nextLine();
        Estudiante estudiante = new Estudiante(nombre, edad, curso);

        
        System.out.println("Detalles de los objetos creados:");
        System.out.println(libro.toString());
        System.out.println(cuenta.toString());
        System.out.println(estudiante.toString());

        sc.close();
    }
}
