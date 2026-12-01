package cap02_secuencial;

/**
 * Propuesto 7: Equivalente de horas en minutos y segundos
 */
import java.util.Scanner;

public class Propuesto07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese la cantidad de horas: ");
        double horas = sc.nextDouble();
        double minutos = horas * 60.0;
        double segundos = horas * 3600.0;
        System.out.printf("Minutos: %.2f%n", minutos);
        System.out.printf("Segundos: %.2f%n", segundos);
        sc.close();
    }
}
