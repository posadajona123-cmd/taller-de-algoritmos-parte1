import java.util.Scanner;

public class Ejercicio7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Cantidad de metros: ");
        double metros = sc.nextDouble();

        double pulgadasTotales = metros * 39.37;
        int pies = (int) (pulgadasTotales / 12);
        double pulgadas = pulgadasTotales % 12;

        System.out.println("Pies: " + pies);
        System.out.println("Pulgadas restantes: " + pulgadas);

        sc.close();
    }

}