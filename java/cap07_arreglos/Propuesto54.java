package cap07_arreglos;

/**
 * Propuesto 54: Ordene 5 números en un vector según la forma que se indique: 'A' (ascendente) o 'D' (descendente).
 */
import java.util.Scanner;

public class Propuesto54 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] v = new int[5];
        for (int i = 0; i < 5; i++) {
            System.out.print("Numero " + (i + 1) + ": ");
            v[i] = scanner.nextInt();
        }
        System.out.print("Forma de ordenamiento ('A' ascendente / 'D' descendente): ");
        char forma = Character.toUpperCase(scanner.next().charAt(0));
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4 - i; j++) {
                if ((forma == 'A' && v[j] > v[j + 1]) || (forma == 'D' && v[j] < v[j + 1])) {
                    int temp = v[j];
                    v[j] = v[j + 1];
                    v[j + 1] = temp;
                }
            }
        }
        System.out.print("\nVector ordenado:");
        for (int i = 0; i < 5; i++) {
            System.out.print(" " + v[i]);
        }
        System.out.println();
        scanner.close();
    }
}
