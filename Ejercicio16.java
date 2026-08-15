import java.util.Scanner;

public class Ejercicio16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double largoLamina = 4;
        double anchoLamina = 1.5;
        double areaLamina = largoLamina * anchoLamina;

        System.out.print("Metros cuadrados que consume cada pieza: ");
        double consumoPieza = sc.nextDouble();

        int piezas = (int) (areaLamina / consumoPieza);
        double desperdicio = areaLamina - piezas * consumoPieza;

        System.out.println("Área de la lámina: " + areaLamina + " m²");
        System.out.println("Piezas fabricadas: " + piezas);
        System.out.println("Desperdicio: " + desperdicio + " m²");

        sc.close();
    }
}
