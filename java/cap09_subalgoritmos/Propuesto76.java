package cap09_subalgoritmos;

/**
 * Propuesto 76: Área de un rectángulo usando una función
 */
import java.util.Scanner;

public class Propuesto76 {
    public static double areaRectangulo(double base, double altura) {
        return base * altura;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese la base del rectángulo: ");
        double base = sc.nextDouble();
        System.out.print("Ingrese la altura del rectángulo: ");
        double altura = sc.nextDouble();
        double area = areaRectangulo(base, altura);
        System.out.printf("Área del rectángulo: %.2f%n", area);
        sc.close();
    }
}
