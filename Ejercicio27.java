import java.util.Scanner;
public class Ejercicio27 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double valor1, valor2, valor3;
        double triangulo, circulo, rectangulo;
        System.out.print("Ingrese valor 1: "); valor1 = sc.nextDouble();
        System.out.print("Ingrese valor 2: "); valor2 = sc.nextDouble();
        System.out.print("Ingrese valor 3 (area): "); valor3 = sc.nextDouble();

        triangulo = (valor1 * valor2) / 2;
        circulo = valor2 = Math.PI * Math.pow(valor1,valor2*2);
        rectangulo = valor1 * valor2;

if (triangulo == valor3) {
    System.out.println("La figura es un triangulo.");
} else if (circulo == valor3) {
    System.out.println("La figura es un circulo.");
} else if (rectangulo == valor3) {
    System.out.println("La figura es un rectangulo.");
} else {
    System.out.println("No coincide con ninguna figura.");
}   
        sc.close();
    }
}




