package cap02_secuencial;

/**
 * Problema 10: Crear un programa que permita convertir una cantidad de segundos en horas, minutos y segundos.
 */
import java.util.Scanner;

public class Problema10 {
    public static void main(String[] args) {
        final int HORA = 3600;
        final int MINUTO = 60;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Tiempo en segundos: ");
        int t = scanner.nextInt();
        int h = t / HORA;
        t = t % HORA;
        int m = t / MINUTO;
        int s = t % MINUTO;
        System.out.println("\nHora: " + h);
        System.out.println("Minuto: " + m);
        System.out.println("Segundo: " + s);
        scanner.close();
    }
}
