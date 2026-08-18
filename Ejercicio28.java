
import java.util.Scanner;
public class Ejercicio28 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double compra, empresa, banco, credito, intereses;
        System.out.print("Ingrese el monto de la compra: ");
        compra = sc.nextDouble();

        if (compra > 500000) {
            empresa = compra * 0.55;
            banco = compra * 0.30;
            credito = compra * 0.15;
        } else {
            empresa = compra * 0.70;
            banco = 0;
            credito = compra * 0.30;
        }

        intereses = credito * 0.20;
        System.out.println("Fondos de la empresa: $" + empresa);
        System.out.println("Prestamo del banco: $" + banco);
        System.out.println("Credito del fabricante: $" + credito);
        System.out.println("Intereses: $" + intereses);
        sc.close();
    }
}