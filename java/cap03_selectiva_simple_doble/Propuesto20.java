package cap03_selectiva_simple_doble;

/**
 * Propuesto 20: Tipo de triángulo según sus lados
 */
import java.util.Scanner;

public class Propuesto20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese la longitud del lado a: ");
        double a = sc.nextDouble();
        System.out.print("Ingrese la longitud del lado b: ");
        double b = sc.nextDouble();
        System.out.print("Ingrese la longitud del lado c: ");
        double c = sc.nextDouble();
        boolean esTriangulo = a > 0 && b > 0 && c > 0
                && a > Math.abs(b - c) && a < b + c
                && b > Math.abs(a - c) && b < a + c
                && c > Math.abs(a - b) && c < a + b;
        if (!esTriangulo) {
            System.out.println("Las longitudes NO forman un triángulo.");
        } else if (a == b && b == c) {
            System.out.println("Triángulo Equilátero");
        } else if (a == b || a == c || b == c) {
            System.out.println("Triángulo Isósceles");
        } else {
            System.out.println("Triángulo Escaleno");
        }
        sc.close();
    }
}
