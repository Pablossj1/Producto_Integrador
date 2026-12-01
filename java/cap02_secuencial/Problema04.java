package cap02_secuencial;

/**
 * Problema 4: Hallar la potencia de a^n, donde «a» y «n» pertenecen a Z+.
 */
import java.util.Scanner;

public class Problema04 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("a: ");
        int a = scanner.nextInt();
        System.out.print("n: ");
        int n = scanner.nextInt();
        int p = (int) Math.pow(a, n);
        System.out.println("\nPotencia: " + p);
        scanner.close();
    }
}
