package cap02_secuencial;

/**
 * Problema 1: Dados dos números enteros, hallar la suma.
 */
import java.util.Scanner;

public class Problema01 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Numero 1: ");
        int n1 = scanner.nextInt();
        System.out.print("Numero 2: ");
        int n2 = scanner.nextInt();
        int s = n1 + n2;
        System.out.println("\nSuma: " + s);
        scanner.close();
    }
}
