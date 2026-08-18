import java.util.Scanner;


public class Ejercicio24 {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double inversion, tasa, intereses, total;
        System.out.print("Ingrese la cantidad invertida: ");
        inversion = sc.nextDouble();
        System.out.print("Ingrese la tasa de interes: ");
        tasa = sc.nextDouble();
        intereses = inversion * tasa / 100;
        if (intereses > 7000) {
            total = inversion + intereses;
            System.out.println("Los intereses exceden $7000.");
            System.out.println("Se reinvertiran los intereses.");
     } else {
            total = inversion;
            System.out.println("Los intereses no exceden $7000.");
            System.out.println("No se reinvertiran los intereses.");
     }
        System.out.println("Dinero final en la cuenta: $" + total);


        sc.close();
        
    }
}

