package cap09_subalgoritmos;

/**
 * Problema 101: Dados 5 números, obtener la suma. Cree una función para resolver el problema.
 */
import java.util.Scanner;

public class Problema101 {
    public static int sumar(int[] num) {
        int s = 0;
        for (int i = 0; i <= 4; i++) {
            s += num[i];
        }
        return s;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] n = new int[5];
        for (int i = 0; i <= 4; i++) {
            System.out.print("Numero " + (i + 1) + ": ");
            n[i] = scanner.nextInt();
        }
        int s = sumar(n);
        System.out.println();
        System.out.println("Suma: " + s);
        scanner.close();
    }
}
