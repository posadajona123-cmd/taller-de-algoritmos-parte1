import java.util.Scanner;

public class Ejercicio23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("M = kilogramos de harina: ");
        double m = sc.nextDouble();
        System.out.print("N = litros de aceite: ");
        double n = sc.nextDouble();
        System.out.print("B1 = precio del bulto de harina: ");
        double b1 = sc.nextDouble();
        System.out.print("B2 = precio de la caja de aceite: ");
        double b2 = sc.nextDouble();
        System.out.print("B3 = precio por kg de harina al detal: ");
        double b3 = sc.nextDouble();
        System.out.print("B4 = precio por litro de aceite al detal: ");
        double b4 = sc.nextDouble();

        int bultosHarina = (int) (m / 24);
        double harinaSuelta = m % 24;

        int cajasAceite = (int) (n / 15);
        double aceiteSuelto = n % 15;

        double ingresoHarina = bultosHarina * b1 + harinaSuelta * b3;
        double ingresoAceite = cajasAceite * b2 + aceiteSuelto * b4;
        double ingresoTotal = ingresoHarina + ingresoAceite;

        System.out.println("Ingreso por harina: " + ingresoHarina);
        System.out.println("Ingreso por aceite: " + ingresoAceite);
        System.out.println("Ingreso total: " + ingresoTotal);

        sc.close();
    }
}