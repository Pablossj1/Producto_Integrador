package cap02_secuencial;

/**
 * Propuesto 6: Área y perímetro de un cuadrado
 */
import java.util.Scanner;

public class Propuesto06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el lado del cuadrado: ");
        double lado = sc.nextDouble();
        double area = lado * lado;
        double perimetro = 4.0 * lado;
        System.out.printf("Área: %.2f%n", area);
        System.out.printf("Perímetro: %.2f%n", perimetro);
        sc.close();
    }
}
