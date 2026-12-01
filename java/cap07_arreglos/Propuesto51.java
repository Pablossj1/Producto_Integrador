package cap07_arreglos;

/**
 * Propuesto 51: Dados 4 números, almacénelos en un vector, luego obtenga la suma y el promedio de los valores almacenados.
 */
import java.util.Scanner;

public class Propuesto51 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] v = new double[4];
        double suma = 0;
        for (int i = 0; i < 4; i++) {
            System.out.print("Numero " + (i + 1) + ": ");
            v[i] = scanner.nextDouble();
            suma += v[i];
        }
        double promedio = suma / 4.0;
        System.out.printf("%nSuma: %.2f%n", suma);
        System.out.printf("Promedio: %.2f%n", promedio);
        scanner.close();
    }
}
