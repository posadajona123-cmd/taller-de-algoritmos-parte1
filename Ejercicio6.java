import java.util.Scanner;

public class Ejercicio6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Cantidad de hombres: ");
        double hombres = sc.nextDouble();
        System.out.print("Cantidad de mujeres: ");
        double mujeres = sc.nextDouble();

        double total = hombres + mujeres;
        double porcentajeHombres = hombres * 100 / total;
        double porcentajeMujeres = mujeres * 100 / total;

        System.out.println("Porcentaje de hombres: " + porcentajeHombres + "%");
        System.out.println("Porcentaje de mujeres: " + porcentajeMujeres + "%");

        sc.close();
    }
}