import java.util.Scanner;

public class Ejercicio12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("MATEMÁTICA");
        System.out.print("Examen: ");
        double matExamen = sc.nextDouble();
        System.out.print("Tarea 1: ");
        double matT1 = sc.nextDouble();
        System.out.print("Tarea 2: ");
        double matT2 = sc.nextDouble();
        System.out.print("Tarea 3: ");
        double matT3 = sc.nextDouble();
        double mat = matExamen * 0.90 + ((matT1 + matT2 + matT3) / 3) * 0.10;

        System.out.println("\nFÍSICA");
        System.out.print("Examen: ");
        double fisExamen = sc.nextDouble();
        System.out.print("Tarea 1: ");
        double fisT1 = sc.nextDouble();
        System.out.print("Tarea 2: ");
        double fisT2 = sc.nextDouble();
        double fis = fisExamen * 0.80 + ((fisT1 + fisT2) / 2) * 0.20;

        System.out.println("\nQUÍMICA");
        System.out.print("Examen: ");
        double quiExamen = sc.nextDouble();
        System.out.print("Tarea 1: ");
        double quiT1 = sc.nextDouble();
        System.out.print("Tarea 2: ");
        double quiT2 = sc.nextDouble();
        System.out.print("Tarea 3: ");
        double quiT3 = sc.nextDouble();
        double qui = quiExamen * 0.85 + ((quiT1 + quiT2 + quiT3) / 3) * 0.15;

        double promedioGeneral = (mat + fis + qui) / 3;

        System.out.println("\nMatemática: " + mat);
        System.out.println("Física: " + fis);
        System.out.println("Química: " + qui);
        System.out.println("Promedio general: " + promedioGeneral);
        sc.close();
    }
}