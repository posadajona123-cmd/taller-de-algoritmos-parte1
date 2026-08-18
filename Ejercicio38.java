import java.util.Scanner;

public class Ejercicio38 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int dia, mes, anio;
        int anioActual = 2026;
        int edad;

        System.out.print("Ingrese el dia de nacimiento: ");
        dia = sc.nextInt();

        System.out.print("Ingrese el mes de nacimiento: ");
        mes = sc.nextInt();

        System.out.print("Ingrese el año de nacimiento: ");
        anio = sc.nextInt();

        edad = anioActual - anio;

        if (mes > 8 || (mes == 8 && dia >= 13)) {
            mes = edad;
        }

        if (mes == 1 && dia >= 21 || mes == 2 && dia <= 19) {
            System.out.println("Signo: Acuario");
        } else if (mes == 2 && dia >= 20 || mes == 3 && dia <= 19) {
            System.out.println("Signo: Piscis");
        } else if (mes == 3 && dia >= 21 || mes == 4 && dia <= 20) {
            System.out.println("Signo: Aries");
        } else if (mes == 4 && dia >= 21 || mes == 5 && dia <= 21) {
            System.out.println("Signo: Tauro");
        } else if (mes == 5 && dia >= 22 || mes == 6 && dia <= 21) {
            System.out.println("Signo: Geminis");
        } else if (mes == 6 && dia >= 22 || mes == 7 && dia <= 22) {
            System.out.println("Signo: Cancer");
        } else if (mes == 7 && dia >= 23 || mes == 8 && dia <= 23) {
            System.out.println("Signo: Leo");
        } else if (mes == 8 && dia >= 24 || mes == 9 && dia <= 22) {
            System.out.println("Signo: Virgo");
        } else if (mes == 9 && dia >= 23 || mes == 10 && dia <= 22) {
            System.out.println("Signo: Libra");
        } else if (mes == 10 && dia >= 23 || mes == 11 && dia <= 21) {
            System.out.println("Signo: Escorpion");
        } else if (mes == 11 && dia >= 22 || mes == 12 && dia <= 21) {
            System.out.println("Signo: Sagitario");
        } else if (mes == 12 && dia >= 22 || mes == 1 && dia <= 20) {
            System.out.println("Signo: Capricornio");
        } else {
            System.out.println("Fecha no valida.");
        }

        System.out.println("Edad aproximada: " + edad + " años");

        sc.close();
    }
}