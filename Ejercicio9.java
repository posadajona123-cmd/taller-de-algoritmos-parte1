import java.util.Scanner;

public class Ejercicio9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Horas trabajadas: ");
        double horas = sc.nextDouble();
        System.out.print("Precio por hora: ");
        double precioHora = sc.nextDouble();

        double sueldoBase = horas * precioHora;
        double impuestos = sueldoBase * 0.20;
        double salarioNeto = sueldoBase - impuestos;

        System.out.println("Sueldo base: " + sueldoBase);
        System.out.println("Descuento de impuestos: " + impuestos);
        System.out.println("Salario neto: " + salarioNeto);

        sc.close();
    }
}