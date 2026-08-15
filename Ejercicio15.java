import java.util.Scanner;

public class Ejercicio15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Lectura anterior: ");
        double anterior = sc.nextDouble();
        System.out.print("Lectura actual: ");
        double actual = sc.nextDouble();
        System.out.print("Costo por kilovatio: ");
        double costo = sc.nextDouble();

        double consumo = actual - anterior;
        double total = consumo * costo;

        System.out.println("Consumo: " + consumo + " kW");
        System.out.println("Total a pagar: " + total);

        sc.close();
    }
}