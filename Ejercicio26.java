import java.util.Scanner;


public class Ejercicio26 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double A, B, C, D, resultado;
        System.out.print("Ingrese A: "); A = sc.nextDouble();
        System.out.print("Ingrese B: "); B = sc.nextDouble();
        System.out.print("Ingrese C: "); C = sc.nextDouble();
        System.out.print("Ingrese D: "); D = sc.nextDouble();
        if (D == 0) {
            resultado = Math.pow(A - C, 2);
            System.out.println("Resultado: " + resultado);
        } else if (D > 0) {
            resultado = Math.pow(A - B, 3) / D;
            System.out.println("Resultado: " + resultado);
        } else {
            System.out.println("D debe ser igual o mayor que 0.");
        }
        
        
        sc.close();
    
    }
}
