package cap02_secuencial;

/**
 * Problema 2: Hallar el cociente y el residuo (resto) de dos números enteros.
 */
import java.util.Scanner;

public class Problema02 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Numero 1: ");
        int n1 = scanner.nextInt();
        System.out.print("Numero 2: ");
        int n2 = scanner.nextInt();
        int c = n1 / n2;
        int r = n1 % n2;
        System.out.println("\nCociente: " + c);
        System.out.println("Residuo: " + r);
        scanner.close();
    }
}
