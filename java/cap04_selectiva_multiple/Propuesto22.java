package cap04_selectiva_multiple;

/**
 * Propuesto 22: Lea un número del 1 al 7 y devuelva el día de la semana, considere que 1 es Domingo.
 */
import java.util.Scanner;

public class Propuesto22 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Numero de dia (1-7): ");
        int dia = scanner.nextInt();
        String nombre;
        switch (dia) {
            case 1: nombre = "Domingo"; break;
            case 2: nombre = "Lunes"; break;
            case 3: nombre = "Martes"; break;
            case 4: nombre = "Miercoles"; break;
            case 5: nombre = "Jueves"; break;
            case 6: nombre = "Viernes"; break;
            case 7: nombre = "Sabado"; break;
            default: nombre = "Dia invalido"; break;
        }
        System.out.println("\nDia: " + nombre);
        scanner.close();
    }
}
