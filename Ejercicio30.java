import java.util.Scanner;

public class Ejercicio30 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int A, B, C, D, N, resultado;
        System.out.print("Ingrese A: "); A = sc.nextInt();
        System.out.print("Ingrese B: "); B = sc.nextInt();
        System.out.print("Ingrese C: "); C = sc.nextInt();
        System.out.print("Ingrese D: "); D = sc.nextInt();

        N = A * 1000 + B * 100 + C * 10 + D;

        if (C >= 5) {
            resultado = A * 1000 + (B + 1) * 100;
        } else {
            resultado = A * 1000 + B * 100;
        }

        System.out.println("Numero original: " + N);
        System.out.println("Numero redondeado: " + resultado);
        sc.close();
    }
}