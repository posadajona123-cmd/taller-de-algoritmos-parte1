import java.util.Scanner;

public class Ejercicio13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Billetes de 50000: ");
        int n1 = sc.nextInt();
        System.out.print("Billetes de 20000: ");
        int n2 = sc.nextInt();
        System.out.print("Billetes de 10000: ");
        int n3 = sc.nextInt();
        System.out.print("Billetes de 5000: ");
        int n4 = sc.nextInt();
        System.out.print("Billetes de 2000: ");
        int n5 = sc.nextInt();
        System.out.print("Billetes de 1000: ");
        int n6 = sc.nextInt();
        System.out.print("Billetes de 500: ");
        int n7 = sc.nextInt();
        System.out.print("Billetes de 100: ");
        int n8 = sc.nextInt();

        double total = n1 * 50000 + n2 * 20000 + n3 * 10000 + n4 * 5000
                     + n5 * 2000 + n6 * 1000 + n7 * 500 + n8 * 100;

        System.out.println("Dinero total en el banco: " + total);

        sc.close();
    }
}