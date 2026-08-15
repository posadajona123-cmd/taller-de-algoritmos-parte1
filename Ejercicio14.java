import java.util.Scanner;

public class Ejercicio14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("a: ");
        double a = sc.nextDouble();
        System.out.print("b: ");
        double b = sc.nextDouble();
        System.out.print("c: ");
        double c = sc.nextDouble();
        System.out.print("d: ");
        double d = sc.nextDouble();
        System.out.print("e: ");
        double e = sc.nextDouble();
        System.out.print("f: ");
        double f = sc.nextDouble();

        double denominador = a * e - b * d;
        double x = (c * e - b * f) / denominador;
        double y = (a * f - c * d) / denominador;

        System.out.println("X = " + x);
        System.out.println("Y = " + y);

        sc.close();
    }
}