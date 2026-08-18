import java.util.Scanner;

public class Ejercicio32 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double P, Q, resultado;
        System.out.print("Ingrese P: "); P = sc.nextDouble();
        System.out.print("Ingrese Q: "); Q = sc.nextDouble();

        resultado = Math.pow(P, 3) + Math.pow(Q, 4) - 2 * Math.pow(P, 2);

        if (resultado > 680) {
            System.out.println("P = " + P);
            System.out.println("Q = " + Q);
        } else {
            System.out.println("Los valores no satisfacen la expresion.");
        }
        
        sc.close();
    }
}