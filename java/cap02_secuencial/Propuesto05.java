package cap02_secuencial;

/**
 * Propuesto 5: Porcentaje de cuatro números enteros respecto a su suma
 */
import java.util.Scanner;

public class Propuesto05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el primer número entero: ");
        int n1 = sc.nextInt();
        System.out.print("Ingrese el segundo número entero: ");
        int n2 = sc.nextInt();
        System.out.print("Ingrese el tercer número entero: ");
        int n3 = sc.nextInt();
        System.out.print("Ingrese el cuarto número entero: ");
        int n4 = sc.nextInt();
        int suma = n1 + n2 + n3 + n4;
        if (suma == 0) {
            System.out.println("Error: La suma de los 4 números es 0, no se puede calcular el porcentaje.");
        } else {
            double p1 = (n1 * 100.0) / suma;
            double p2 = (n2 * 100.0) / suma;
            double p3 = (n3 * 100.0) / suma;
            double p4 = (n4 * 100.0) / suma;
            System.out.println("Suma total: " + suma);
            System.out.printf("Porcentaje 1: %.2f%%%n", p1);
            System.out.printf("Porcentaje 2: %.2f%%%n", p2);
            System.out.printf("Porcentaje 3: %.2f%%%n", p3);
            System.out.printf("Porcentaje 4: %.2f%%%n", p4);
        }
        sc.close();
    }
}
