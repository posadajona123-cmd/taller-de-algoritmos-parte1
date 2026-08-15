import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Total de la compra: ");
        double compra = sc.nextDouble();

        double descuento = compra * 0.15;
        double total = compra - descuento;

        System.out.println("Descuento: " + descuento);
        System.out.println("Total a pagar: " + total);

        sc.close();
    }
}