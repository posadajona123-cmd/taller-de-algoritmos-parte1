import java.util.Scanner;

public class Ejercicio22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Precio al contado (P): ");
        double precioContado = sc.nextDouble();
        System.out.print("Valor de cada cuota (T): ");
        double cuota = sc.nextDouble();

        double totalCuotas = cuota * 12;
        double recargo = totalCuotas - precioContado;
        double porcentajeRecargo = recargo * 100 / precioContado;

        System.out.println("Total pagando en cuotas: " + totalCuotas);
        System.out.println("Recargo: " + recargo);
        System.out.println("Porcentaje de recargo: " + porcentajeRecargo + "%");

        sc.close();
    }
}