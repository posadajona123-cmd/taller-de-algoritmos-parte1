import java.util.Scanner;

public class Ejercicio35 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double temperatura;

        System.out.print("Ingrese la temperatura en grados Fahrenheit: ");
        temperatura = sc.nextDouble();

        if (temperatura > 85) {
            System.out.println("Deporte: Natacion");
        } else if (temperatura > 70 && temperatura < 85) {
            System.out.println("Deporte: Tenis");
        } else if (temperatura > 32 && temperatura <= 70) {
            System.out.println("Deporte: Golf");
        } else if (temperatura > 10 && temperatura <= 32) {
            System.out.println("Deporte: Esqui");
        } else {
            System.out.println("Deporte: Marcha");
        }

        sc.close();
    }
}