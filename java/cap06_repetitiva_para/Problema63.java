package cap06_repetitiva_para;

/**
 * Problema 63: Dados 2 números, diga si son amigos o no (Para).
 */
import java.util.Scanner;

public class Problema63 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Numero 1: ");
        int n1 = scanner.nextInt();
        System.out.print("Numero 2: ");
        int n2 = scanner.nextInt();

        int s1 = 0, s2 = 0;
        for (int i = 1; i <= n1 / 2; i++) {
            if (n1 % i == 0) {
                s1 += i;
            }
        }
        for (int i = 1; i <= n2 / 2; i++) {
            if (n2 % i == 0) {
                s2 += i;
            }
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
