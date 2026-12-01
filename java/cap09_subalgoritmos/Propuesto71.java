package cap09_subalgoritmos;

/**
 * Propuesto 71: Área y perímetro de un cuadrado usando un procedimiento
 */
import java.util.Scanner;

public class Propuesto71 {
    public static void cuadrado(double lado, double[] salida) {
        salida[0] = lado * lado;
        salida[1] = 4 * lado;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el lado del cuadrado: ");
        double lado = sc.nextDouble();
        double[] salida = new double[2];
        cuadrado(lado, salida);
        System.out.printf("Área: %.2f%n", salida[0]);
        System.out.printf("Perímetro: %.2f%n", salida[1]);
        sc.close();
    }
}
