import java.util.Scanner;

public class Ejercicio20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Capital del préstamo (X): ");
        double capital = sc.nextDouble();
        System.out.print("Intereses pagados (Y): ");
        double intereses = sc.nextDouble();

        double tiempo = 4;
        double razonAnual = intereses * 100 / (capital * tiempo);

        System.out.println("Porcentaje anual cobrado: " + razonAnual + "%");

        sc.close();
    }
}