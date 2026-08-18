import java.util.Scanner;

public class Ejercicio44 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double inversionTotal;
        double hipoteca;
        double inversionPersona;
        double inversionSocio;
        double resto;

        System.out.print("Ingrese el monto total de la inversion: ");
        inversionTotal = sc.nextDouble();

        System.out.print("Ingrese el monto de la hipoteca: ");
        hipoteca = sc.nextDouble();

        if (hipoteca < 1000000) {

            inversionPersona = inversionTotal * 0.50;
            inversionSocio = inversionTotal * 0.50;

        } else {

            inversionPersona = hipoteca;

            resto = inversionTotal - hipoteca;

            inversionPersona = inversionPersona + (resto / 2);
            inversionSocio = resto / 2;
        }

        System.out.println("\n--- RESULTADOS ---");
        System.out.println("Inversion del dueño: $" + inversionPersona);
        System.out.println("Inversion del socio: $" + inversionSocio);

        sc.close();
    }
}