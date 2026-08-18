import java.util.Scanner;
public class Ejercicio31 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double km, pago;
        System.out.print("Kilometros recorridos: ");
        km = sc.nextDouble();

        if (km <= 300) {
            pago = 5000;
        } else if (km <= 1000) {
            pago = 5000 + (km - 300) * 200;
        } else {
            pago = 5000 + 700 * 200 + (km - 1000) * 150;
        }

        System.out.println("Total a pagar: Bs. " + pago);
        sc.close();
    }
}