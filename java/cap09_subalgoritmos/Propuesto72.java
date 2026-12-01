package cap09_subalgoritmos;

/**
 * Propuesto 72: Promedio de las dos notas mayores usando un procedimiento
 */
import java.util.Scanner;

public class Propuesto72 {
    public static void promedio(double n1, double n2, double n3, double[] salida) {
        double menor = Math.min(n1, Math.min(n2, n3));
        salida[0] = (n1 + n2 + n3 - menor) / 2.0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese la nota 1: ");
        double n1 = sc.nextDouble();
        System.out.print("Ingrese la nota 2: ");
        double n2 = sc.nextDouble();
        System.out.print("Ingrese la nota 3: ");
        double n3 = sc.nextDouble();
        double[] salida = new double[1];
        promedio(n1, n2, n3, salida);
        System.out.printf("Promedio de las dos notas mayores: %.2f%n", salida[0]);
        sc.close();
    }
}
