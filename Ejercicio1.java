import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Edad de la persona 1: ");
        double edad1 = sc.nextDouble();
        System.out.print("Edad de la persona 2: ");
        double edad2 = sc.nextDouble();
        System.out.print("Edad de la persona 3: ");
        double edad3 = sc.nextDouble();

        double promedio = (edad1 + edad2 + edad3) / 3;

        System.out.println("Promedio de edad: " + promedio);

        sc.close();
    }
}