package cap07_arreglos;

/**
 * Problema 76: Lea 4 números y almacénelos en un vector llamado «A», y otros 4 números en un vector llamado «B», y determine cuántos números de «A» se encuentran en «B».
 */
import java.util.Scanner;

public class Problema76 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] a = new int[4];
        int[] b = new int[4];
        System.out.println("Arreglo A");
        System.out.println("==========");
        for (int i = 0; i <= 3; i++) {
            System.out.print("Numero " + (i + 1) + ": ");
            a[i] = scanner.nextInt();
        }
        System.out.println();
        System.out.println("Arreglo B");
        System.out.println("==========");
        for (int i = 0; i <= 3; i++) {
            System.out.print("Numero " + (i + 1) + ": ");
            b[i] = scanner.nextInt();
        }
        int c = 0;
        for (int i = 0; i <= 3; i++) {
            for (int j = 0; j <= 3; j++) {
                if (a[i] == b[j]) {
                    c += 1;
                }
            }
        }
        System.out.println();
        System.out.println("Cantidad: " + c);
        scanner.close();
    }
}
