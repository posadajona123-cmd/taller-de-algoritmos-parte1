import java.util.Scanner;

public class Ejercicio21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Cantidad de naranjas (X): ");
        double naranjas = sc.nextDouble();
        System.out.print("Precio por docena (Y): ");
        double precioDocena = sc.nextDouble();
        System.out.print("Total obtenido por la venta (K): ");
        double totalVenta = sc.nextDouble();

        double costoCompra = (naranjas / 12) * precioDocena;
        double ganancia = totalVenta - costoCompra;
        double porcentajeGanancia = ganancia * 100 / costoCompra;

        System.out.println("Costo de compra: " + costoCompra);
        System.out.println("Ganancia: " + ganancia);
        System.out.println("Porcentaje de ganancia: " + porcentajeGanancia + "%");

        sc.close();
    }
}