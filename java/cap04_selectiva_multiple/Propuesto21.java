package cap04_selectiva_multiple;

/**
 * Propuesto 21: Dado el número de un mes (1-12), devolver el mes en letras.
 */
import java.util.Scanner;

public class Propuesto21 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Numero de mes (1-12): ");
        int mes = scanner.nextInt();
        String nombre;
        switch (mes) {
            case 1: nombre = "Enero"; break;
            case 2: nombre = "Febrero"; break;
            case 3: nombre = "Marzo"; break;
            case 4: nombre = "Abril"; break;
            case 5: nombre = "Mayo"; break;
            case 6: nombre = "Junio"; break;
            case 7: nombre = "Julio"; break;
            case 8: nombre = "Agosto"; break;
            case 9: nombre = "Septiembre"; break;
            case 10: nombre = "Octubre"; break;
            case 11: nombre = "Noviembre"; break;
            case 12: nombre = "Diciembre"; break;
            default: nombre = "Mes invalido"; break;
        }
        System.out.println("\nMes: " + nombre);
        scanner.close();
    }
}
