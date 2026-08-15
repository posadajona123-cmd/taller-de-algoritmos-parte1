import java.util.Scanner;

public class Ejercicio18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Cantidad surtida en galones: ");
        double galones = sc.nextDouble();

        double litros = galones * 3.785;
        double total = litros * 100;

        System.out.println("Litros surtidos: " + litros);
        System.out.println("Total a cobrar: " + total + " Bolívares");

        sc.close();
    }
}