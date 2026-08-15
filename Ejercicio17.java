import java.util.Scanner;

public class Ejercicio17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Precio final pagado: ");
        double precioFinal = sc.nextDouble();
        System.out.print("Precio de venta al público (PVP): ");
        double pvp = sc.nextDouble();

        double descuento = (pvp - precioFinal) * 100 / pvp;

        System.out.println("Porcentaje de descuento: " + descuento + "%");

        sc.close();
    }
}
