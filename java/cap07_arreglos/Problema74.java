package cap07_arreglos;

/**
 * Problema 74: Dados 5 números, obtener la cantidad de números primos ingresados.
 */
import java.util.Scanner;

public class Problema74 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] n = new int[5];
        for (int i = 0; i <= 4; i++) {
            System.out.print("Numero " + (i + 1) + ": ");
            n[i] = scanner.nextInt();
        }
        int c = 0;
        for (int i = 0; i <= 4; i++) {
            int val = n[i];
            if (val > 1) {
                boolean flag = true;
                for (int j = 2; j <= val / 2; j++) {
                    if (val % j == 0) {
                        flag = false;
                        break;
                    }
                }
                if (flag) {
                    c += 1;
                }
            }
        }
        System.out.println();
        System.out.println("Cantidad: " + c);
        scanner.close();
    }
}
