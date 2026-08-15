import java.util.Scanner;

public class Ejercicio10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Cantidad de chelines austriacos: ");
        double chelines = sc.nextDouble();
        double pesetasDesdeChelines = chelines * 956.871 / 100;

        System.out.print("Cantidad de dracmas griegos: ");
        double dracmas = sc.nextDouble();
        double pesetasDesdeDracmas = dracmas * 88.607 / 100;
        double francosFranceses = pesetasDesdeDracmas / 20.110;

        System.out.print("Cantidad de pesetas: ");
        double pesetas = sc.nextDouble();
        double dolares = pesetas / 122.499;
        double liras = pesetas * 100 / 9.289;

        System.out.println("Chelines a pesetas: " + pesetasDesdeChelines);
        System.out.println("Dracmas a francos franceses: " + francosFranceses);
        System.out.println("Pesetas a dólares: " + dolares);
        System.out.println("Pesetas a liras italianas: " + liras);

        sc.close();
    }
}