package cap04_selectiva_multiple;

/**
 * Propuesto 23: Dados los operadores aritméticos (+, -, * y /), devuelva el nombre del operador (Suma, Resta, Multiplicación, División).
 */
import java.util.Scanner;

public class Propuesto23 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Operador (+, -, *, /): ");
        String op = scanner.next().trim();
        String nombre;
        switch (op) {
            case "+": nombre = "Suma"; break;
            case "-": nombre = "Resta"; break;
            case "*": nombre = "Multiplicacion"; break;
            case "/": nombre = "Division"; break;
            default: nombre = "Operador invalido"; break;
        }
        System.out.println("\nNombre del operador: " + nombre);
        scanner.close();
    }
}
