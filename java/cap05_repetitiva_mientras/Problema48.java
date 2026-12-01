package cap05_repetitiva_mientras;

/**
 * Problema 48: Dados 2 números, diga si son amigos (Mientras).
 */
import java.util.Scanner;

public class Problema48 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Numero 1: ");
        int n1 = scanner.nextInt();
        System.out.print("Numero 2: ");
        int n2 = scanner.nextInt();

        int s1 = 0, s2 = 0;
        int i = 1;
        while (i <= n1 / 2) {
            if (n1 % i == 0) {
                s1 += i;
            }
            i++;
        }

        i = 1;
        while (i <= n2 / 2) {
            if (n2 % i == 0) {
                s2 += i;
            }
            i++;
        }

        String r;
        if (n1 == s2 && n2 == s1) {
            r = "SON AMIGOS";
        } else {
            r = "NO SON AMIGOS";
        }
        System.out.println("\nResultado: " + r);
        scanner.close();
    }
}
