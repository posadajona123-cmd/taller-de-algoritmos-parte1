import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Capital a invertir: ");
        double capital = sc.nextDouble();

        double interes = capital * 0.02;
        double total = capital + interes;

        System.out.println("Ganancia después de un mes: " + interes);
        System.out.println("Dinero total: " + total);

        sc.close();
    }
}