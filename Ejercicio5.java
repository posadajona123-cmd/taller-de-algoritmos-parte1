import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Calificación parcial 1: ");
        double p1 = sc.nextDouble();
        System.out.print("Calificación parcial 2: ");
        double p2 = sc.nextDouble();
        System.out.print("Calificación parcial 3: ");
        double p3 = sc.nextDouble();
        System.out.print("Calificación del examen final: ");
        double examen = sc.nextDouble();
        System.out.print("Calificación del trabajo final: ");
        double trabajo = sc.nextDouble();

        double promedioParciales = (p1 + p2 + p3) / 3;
        double notaFinal = promedioParciales * 0.55 + examen * 0.30 + trabajo * 0.15;

        System.out.println("Promedio de parciales: " + promedioParciales);
        System.out.println("Calificación final: " + notaFinal);

        sc.close();
    }
}