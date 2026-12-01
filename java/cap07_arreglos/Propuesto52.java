package cap07_arreglos;

/**
 * Propuesto 52: Dados 4 números, almacénelos en un vector, obtenga el número mayor y menor.
 */
import java.util.Scanner;

public class Propuesto52 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] v = new double[4];
        for (int i = 0; i < 4; i++) {
            System.out.print("Numero " + (i + 1) + ": ");
            v[i] = scanner.nextDouble();
        }
        double mayor = v[0];
        double menor = v[0];
        for (int i = 1; i < 4; i++) {
            if (v[i] > mayor) mayor = v[i];
            if (v[i] < menor) menor = v[i];
        }
        System.out.println("\nMayor: " + mayor);
        System.out.println("Menor: " + menor);
        scanner.close();
    }
}
