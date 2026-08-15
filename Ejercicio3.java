import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Sueldo base: ");
        double sueldoBase = sc.nextDouble();
        System.out.print("Venta 1: ");
        double venta1 = sc.nextDouble();
        System.out.print("Venta 2: ");
        double venta2 = sc.nextDouble();
        System.out.print("Venta 3: ");
        double venta3 = sc.nextDouble();

        double ventas = venta1 + venta2 + venta3;
        double comision = ventas * 0.10;
        double total = sueldoBase + comision;

        System.out.println("Comisiones: " + comision);
        System.out.println("Total a recibir: " + total);

        sc.close();
    }
}