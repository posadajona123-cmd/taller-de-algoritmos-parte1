import java.util.Scanner;

public class Ejercicio34 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int categoria;
        double sueldo, aumento, nuevoSueldo;

        System.out.print("Ingrese la categoria del trabajador: ");
        categoria = sc.nextInt();

        System.out.print("Ingrese el sueldo del trabajador: ");
        sueldo = sc.nextDouble();

        if (categoria == 1) {
            aumento = sueldo * 0.15;
        } else if (categoria == 2) {
            aumento = sueldo * 0.10;
        } else if (categoria == 3) {
            aumento = sueldo * 0.08;
        } else if (categoria == 4) {
            aumento = sueldo * 0.07;
        } else {
            aumento = 0;
            System.out.println("Categoria no valida.");
        }

        nuevoSueldo = sueldo + aumento;

        System.out.println("Categoria: " + categoria);
        System.out.println("Nuevo sueldo: " + nuevoSueldo);

        sc.close();
    }
}