import java.util.Scanner;
public class Ejercicio25 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double sueldo, aumento, nuevoSueldo;
        System.out.print("Ingrese el sueldo: ");
        sueldo = sc.nextDouble();
        if (sueldo < 40000) {
            aumento = sueldo * 0.15;
        } else {
            aumento = sueldo * 0.12;
        }
        nuevoSueldo = sueldo + aumento;
        System.out.println("Nuevo sueldo: Bs. " + nuevoSueldo);
        sc.close();
    }
}