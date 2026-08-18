import java.util.Scanner;

public class Ejercicio39 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double precio;
        double porcentajeAuto;
        double porcentajeTerreno;
        double devaluacion;
        double incremento;
        double mitadIncremento;

        System.out.print("Ingrese el precio del automovil y del terreno: ");
        precio = sc.nextDouble();

        System.out.print("Ingrese el porcentaje de devaluacion anual del automovil: ");
        porcentajeAuto = sc.nextDouble();

        System.out.print("Ingrese el porcentaje de incremento anual del terreno: ");
        porcentajeTerreno = sc.nextDouble();

        devaluacion = precio * porcentajeAuto / 100 * 3;
        incremento = precio * porcentajeTerreno / 100 * 3;

        mitadIncremento = incremento / 2;

        if (devaluacion <= mitadIncremento) {
            System.out.println("Debe comprar el automovil.");
        } else {
            System.out.println("Debe comprar el terreno.");
        }

        System.out.println("Devaluacion del automovil: " + devaluacion);
        System.out.println("Incremento del terreno: " + incremento);
        System.out.println("Mitad del incremento: " + mitadIncremento);

        sc.close();
    }
}