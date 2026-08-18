import java.util.Scanner;

public class Ejercicio42 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int edadMeses;
        double hemoglobina;
        String sexo;
        double minimo;
        double maximo;

        System.out.print("Ingrese la edad en meses: ");
        edadMeses = sc.nextInt();

        System.out.print("Ingrese el sexo (M/F): ");
        sexo = sc.next();

        System.out.print("Ingrese el nivel de hemoglobina: ");
        hemoglobina = sc.nextDouble();

        minimo = 0;
        maximo = 0;

        if (edadMeses >= 0 && edadMeses <= 1) {
            minimo = 13;
            maximo = 26;

        } else if (edadMeses > 1 && edadMeses <= 6) {
            minimo = 10;
            maximo = 18;

        } else if (edadMeses > 6 && edadMeses <= 12) {
            minimo = 11;
            maximo = 15;

        } else if (edadMeses > 12 && edadMeses <= 60) {
            minimo = 11.5;
            maximo = 15;

        } else if (edadMeses > 60 && edadMeses <= 120) {
            minimo = 12.6;
            maximo = 15.5;

        } else if (edadMeses > 120 && edadMeses <= 180) {
            minimo = 13;
            maximo = 15.5;

        } else if (edadMeses > 180 && sexo.equalsIgnoreCase("F")) {
            minimo = 12;
            maximo = 16;

        } else if (edadMeses > 180 && sexo.equalsIgnoreCase("M")) {
            minimo = 14;
            maximo = 18;

        } else {
            System.out.println("Datos no validos.");
            sc.close();
            return;
        }

        if (hemoglobina < minimo || hemoglobina > maximo) {
            System.out.println("La persona tiene anemia.");
        } else {
            System.out.println("La persona no tiene anemia.");
        }

        System.out.println("Rango correspondiente: " + minimo + " - " + maximo + " g%");
        System.out.println("Hemoglobina: " + hemoglobina + " g%");

        sc.close();
    }
}