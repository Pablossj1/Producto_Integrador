package cap05_repetitiva_mientras;

/**
 * Problema 54: Dado un número y su base, determine si el número pertenece a la base ingresada (Mientras).
 */
import java.util.Scanner;

public class Problema54 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Numero: ");
        int n = scanner.nextInt();
        System.out.print("Base: ");
        int b = scanner.nextInt();
        boolean flag = true;
        int temp = n;
        while (temp > 0) {
            int d = temp % 10;
            temp /= 10;
            if (d >= b) {
                flag = false;
                break;
            }
        }
        String r;
        if (flag) {
            r = "BASE CORRECTA";
        } else {
            r = "BASE INCORRECTA";
        }
        System.out.println("\nResultado: " + r);
        scanner.close();
    }
}
