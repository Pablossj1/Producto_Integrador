package cap07_arreglos;

/**
 * Propuesto 57: Ingrese 6 números en una matriz de 3x2 y obtenga el promedio aritmético.
 */
import java.util.Scanner;

public class Propuesto57 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[][] m = new double[3][2];
        double suma = 0;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print("Matriz[" + i + "][" + j + "]: ");
                m[i][j] = scanner.nextDouble();
                suma += m[i][j];
            }
        }
        double promedio = suma / 6.0;
        System.out.printf("%nPromedio aritmetico: %.2f%n", promedio);
        scanner.close();
    }
}
