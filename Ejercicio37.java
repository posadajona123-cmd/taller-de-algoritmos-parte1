import java.util.Scanner;

public class Ejercicio37 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double A, B, C;
        double S, area;

        System.out.print("Ingrese el lado A: ");
        A = sc.nextDouble();

        System.out.print("Ingrese el lado B: ");
        B = sc.nextDouble();

        System.out.print("Ingrese el lado C: ");
        C = sc.nextDouble();

        if (A + B > C && A + C > B && B + C > A) {

            if (A == B && B == C) {
                System.out.println("El triangulo es equilatero.");
            } else if (A == B || A == C || B == C) {
                System.out.println("El triangulo es isosceles.");
            } else {
                System.out.println("El triangulo es escaleno.");
            }

            S = (A + B + C) / 2;

            area = Math.sqrt(S * (S - A) * (S - B) * (S - C));

            System.out.println("Area del triangulo: " + area);

        } else {
            System.out.println("Los lados no forman un triangulo.");
        }

        sc.close();
    }
}