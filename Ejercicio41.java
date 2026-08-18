import java.util.Scanner;

public class Ejercicio41 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double hectareas;
        double superficie;
        double areaPino;
        double areaOyamel;
        double areaCedro;
        double pinos;
        double oyameles;
        double cedros;

        System.out.print("Ingrese la cantidad de hectareas: ");
        hectareas = sc.nextDouble();

        superficie = hectareas * 10000;

        if (superficie > 1000000) {
            areaPino = superficie * 0.70;
            areaOyamel = superficie * 0.20;
            areaCedro = superficie * 0.10;
        } else {
            areaPino = superficie * 0.50;
            areaOyamel = superficie * 0.30;
            areaCedro = superficie * 0.20;
        }

        pinos = (areaPino / 10) * 8;
        oyameles = (areaOyamel / 15) * 15;
        cedros = (areaCedro / 18) * 10;

        System.out.println("Superficie total: " + superficie + " m2");
        System.out.println("Pinos: " + pinos);
        System.out.println("Oyameles: " + oyameles);
        System.out.println("Cedros: " + cedros);

        sc.close();
    }
}