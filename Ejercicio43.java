import java.util.Scanner;

public class Ejercicio43 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double capital;
        double prestamo = 0;
        double presupuesto;
        double equipo;
        double mobiliario;
        double resto;
        double insumos;
        double incentivos;

        System.out.print("Ingrese el capital actual de la empresa: ");
        capital = sc.nextDouble();

        if (capital < 0) {
            prestamo = 10000 - capital;
            presupuesto = 10000;
        } else if (capital <= 20000) {
            prestamo = 20000 - capital;
            presupuesto = 20000;
        } else {
            prestamo = 0;
            presupuesto = capital;
        }

        equipo = 5000;
        mobiliario = 2000;

        resto = presupuesto - equipo - mobiliario;

        insumos = resto / 2;
        incentivos = resto / 2;

        System.out.println("\n--- RESULTADOS ---");
        System.out.println("Presupuesto disponible: $" + presupuesto);
        System.out.println("Prestamo bancario: $" + prestamo);
        System.out.println("Equipo de computo: $" + equipo);
        System.out.println("Mobiliario: $" + mobiliario);
        System.out.println("Compra de insumos: $" + insumos);
        System.out.println("Incentivos al personal: $" + incentivos);

        sc.close();
    }
}