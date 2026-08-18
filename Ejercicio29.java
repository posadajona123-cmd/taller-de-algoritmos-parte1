import java.util.Scanner;

public class Ejercicio29 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double v1, v2, v3, total, salario, p1, p2, p3;
        System.out.print("Ventas departamento 1: "); v1 = sc.nextDouble();
        System.out.print("Ventas departamento 2: "); v2 = sc.nextDouble();
        System.out.print("Ventas departamento 3: "); v3 = sc.nextDouble();
        System.out.print("Salario mensual: "); salario = sc.nextDouble();

        total = v1 + v2 + v3;
        p1 = v1 * 100 / total;
        p2 = v2 * 100 / total;
        p3 = v3 * 100 / total;

        if (p1 > 33) salario = salario * 1.20;
        System.out.println("Pago departamento 1: $" + salario);

        if (p2 > 33) salario = salario * 1.20;
        System.out.println("Pago departamento 2: $" + salario);

        if (p3 > 33) salario = salario * 1.20;
        System.out.println("Pago departamento 3: $" + salario);

        sc.close();
    }
}
