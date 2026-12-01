package cap02_secuencial;

/**
 * Propuesto 9: Área y perímetro de un rectángulo
 */
import java.util.Scanner;

public class Propuesto09 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese la base del rectángulo: ");
        double base = sc.nextDouble();
        System.out.print("Ingrese la altura del rectángulo: ");
        double altura = sc.nextDouble();
        double area = base * altura;
        double perimetro = 2.0 * (base + altura);
        System.out.printf("Área: %.2f%n", area);
        System.out.printf("Perímetro: %.2f%n", perimetro);
        sc.close();
    }
}
