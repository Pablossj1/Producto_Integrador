package cap07_arreglos;

/**
 * Problema 71: Dados 5 números, obtener la suma.
 */
import java.util.Scanner;

public class Problema71 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] n = new int[5];
        int s = 0;
        for (int i = 0; i <= 4; i++) {
            System.out.print("Numero " + (i + 1) + ": ");
            n[i] = scanner.nextInt();
        }
        for (int i = 0; i <= 4; i++) {
            s += n[i];
        }
        System.out.println();
        System.out.println("Suma: " + s);
        scanner.close();
    }
}
