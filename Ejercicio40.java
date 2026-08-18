import java.util.Scanner;

public class Ejercicio40 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double lecturaAnterior;
        double lecturaActual;
        double consumo;
        double costo;
        double monto;

        System.out.print("Ingrese la lectura anterior: ");
        lecturaAnterior = sc.nextDouble();

        System.out.print("Ingrese la lectura actual: ");
        lecturaActual = sc.nextDouble();

        consumo = lecturaActual - lecturaAnterior;

        if (consumo >= 0 && consumo <= 100) {
            costo = 2622.00;
        } else if (consumo <= 300) {
            costo = 79.78;
        } else if (consumo <= 500) {
            costo = 89.52;
        } else {
            costo = 97.95;
        }

        monto = consumo * costo;

        System.out.println("Consumo: " + consumo + " Kwh");
        System.out.println("Monto a pagar: " + monto + " Bs.");

        sc.close();
    }
}