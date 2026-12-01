package cap07_arreglos;

/**
 * Problema 73: Dados 5 números y un divisor, determinar cuantos números múltiplos hay del divisor en los 5 números ingresados.
 */
import java.util.Scanner;

public class Problema73 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] n = new int[5];
        for (int i = 0; i <= 4; i++) {
            System.out.print("Numero " + (i + 1) + ": ");
            n[i] = scanner.nextInt();
        }
        System.out.print("Divisor: ");
        int d = scanner.nextInt();
        int c = 0;
        for (int i = 0; i <= 4; i++) {
            if (n[i] % d == 0) {
                c += 1;
            }
        }
        System.out.println();
        System.out.println("Cantidad: " + c);
        scanner.close();
    }
}
