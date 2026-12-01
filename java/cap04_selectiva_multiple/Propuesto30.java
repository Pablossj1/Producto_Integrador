package cap04_selectiva_multiple;

/**
 * Propuesto 30: Dada una fecha (día, mes, año), determine cuántos días faltan para que acabe el año (considere año bisiesto).
 */
import java.util.Scanner;

public class Propuesto30 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Dia: ");
        int dia = scanner.nextInt();
        System.out.print("Mes (1-12): ");
        int mes = scanner.nextInt();
        System.out.print("Anio: ");
        int anio = scanner.nextInt();

        boolean bisiesto = (anio % 4 == 0 && anio % 100 != 0) || (anio % 400 == 0);
        int[] diasMes = {31, bisiesto ? 29 : 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

        if (mes >= 1 && mes <= 12 && dia >= 1 && dia <= diasMes[mes - 1]) {
            int transcurridos = dia;
            for (int i = 0; i < mes - 1; i++) {
                transcurridos += diasMes[i];
            }
            int totalAnio = bisiesto ? 366 : 365;
            int faltan = totalAnio - transcurridos;
            System.out.println("\nDias que faltan para acabar el anio: " + faltan);
        } else {
            System.out.println("\nFecha invalida");
        }
        scanner.close();
    }
}
