package cap03_selectiva_simple_doble;

/**
 * Propuesto 16: Promedio de las tres mejores notas de cuatro y condición de aprobación
 */
import java.util.Scanner;

public class Propuesto16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese la nota 1: ");
        double n1 = sc.nextDouble();
        System.out.print("Ingrese la nota 2: ");
        double n2 = sc.nextDouble();
        System.out.print("Ingrese la nota 3: ");
        double n3 = sc.nextDouble();
        System.out.print("Ingrese la nota 4: ");
        double n4 = sc.nextDouble();
        double menor = n1;
        if (n2 < menor) menor = n2;
        if (n3 < menor) menor = n3;
        if (n4 < menor) menor = n4;
        double promedio = (n1 + n2 + n3 + n4 - menor) / 3.0;
        System.out.printf("Promedio de las 3 mejores notas: %.2f%n", promedio);
        if (promedio >= 11.0) {
            System.out.println("Aprobado");
        } else {
            System.out.println("Desaprobado");
        }
        sc.close();
    }
}
