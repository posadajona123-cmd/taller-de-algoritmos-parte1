import java.util.Scanner;

public class Ejercicio11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nombre del trabajador: ");
        String nombre = sc.nextLine();
        System.out.print("Horas normales trabajadas: ");
        double horasNormales = sc.nextDouble();
        System.out.print("Pago por hora normal: ");
        double pagoHora = sc.nextDouble();
        System.out.print("Horas extras trabajadas: ");
        double horasExtras = sc.nextDouble();
        System.out.print("Número de hijos: ");
        int hijos = sc.nextInt();

        double sueldoNormal = horasNormales * pagoHora;
        double pagoHoraExtra = pagoHora * 1.25;
        double pagoExtras = horasExtras * pagoHoraExtra;
        double sueldoBase = sueldoNormal + pagoExtras;

        double paro = sueldoBase * 0.05;
        double politica = sueldoBase * 0.02;
        double ahorro = sueldoBase * 0.07;
        double deducciones = paro + politica + ahorro;

        double actualizacion = 25000;
        double asignacionHijos = hijos * 17300;
        double primaHogar = 18000;
        double asignaciones = actualizacion + asignacionHijos + primaHogar;

        double sueldoNeto = sueldoBase + asignaciones - deducciones;

        System.out.println("\nTrabajador: " + nombre);
        System.out.println("Sueldo normal: " + sueldoNormal);
        System.out.println("Pago por horas extras: " + pagoExtras);
        System.out.println("Sueldo base: " + sueldoBase);
        System.out.println("Asignaciones: " + asignaciones);
        System.out.println("Deducciones: " + deducciones);
        System.out.println("Sueldo neto: " + sueldoNeto);

        sc.close();
    }
}