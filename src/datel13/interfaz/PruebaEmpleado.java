package datel13.interfaz;

import datel13.negocio.Empleado;
import java.util.Scanner;

public class PruebaEmpleado {
    public static void main(String[] args) {

        Empleado em1, em2;
        String nombre, apellido;
        double salario;

        Scanner sc = new Scanner(System.in);

        // ---- EMPLEADO 1 ------
        System.out.println("Ingrese su nombre:");
        nombre = sc.nextLine();

        System.out.println("Ingrese su apellido:");
        apellido = sc.nextLine();

        System.out.println("Ingrese su salario:");
        salario = sc.nextDouble();

        em1 = new Empleado(nombre, apellido, salario);

        // limpiar buffer
        sc.nextLine();

        // ----- EMPLEADO 2 -----
        System.out.println("\nIngrese nombre del segundo empleado:");
        nombre = sc.nextLine();

        System.out.println("Ingrese apellido del segundo empleado:");
        apellido = sc.nextLine();

        System.out.println("Ingrese salario del segundo empleado:");
        salario = sc.nextDouble();

        em2 = new Empleado(nombre, apellido, salario);

        // -------Mostrar salarios anuales -----
        System.out.println("\n --- Salarios anuales iniciales ---");
        System.out.printf("%s: %.2f\n", em1.getNombre(), em1.getSalario() * 12);
        System.out.printf("%s: %.2f\n", em2.getNombre(), em2.getSalario() * 12);

        // ------ Aumento del 10% ------
        em1.setSalario(em1.getSalario() * 1.10);
        em2.setSalario(em2.getSalario() * 1.10);

        // ------ Mostrar nuevos salarios ------
        System.out.println("\n--- Salarios con el aumento del 10% ---");
        System.out.printf("%s: %.2f\n", em1.getNombre(), em1.getSalario() * 12);
        System.out.printf("%s: %.2f\n", em2.getNombre(), em2.getSalario() * 12);
    }
}