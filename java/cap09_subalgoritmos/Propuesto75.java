package cap09_subalgoritmos;

/**
 * Propuesto 75: Clasificar un carácter usando un procedimiento
 */
import java.util.Scanner;

public class Propuesto75 {
    public static void clasificarCaracter(char c, String[] salida) {
        char lower = Character.toLowerCase(c);
        if (lower == 'a' || lower == 'e' || lower == 'i' || lower == 'o' || lower == 'u') {
            salida[0] = "Vocal";
        } else if (Character.isUpperCase(c)) {
            salida[0] = "Letra mayúscula";
        } else if (Character.isLowerCase(c)) {
            salida[0] = "Letra minúscula";
        } else if (Character.isDigit(c)) {
            salida[0] = "Número";
        } else {
            salida[0] = "Símbolo";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un carácter: ");
        String entrada = sc.nextLine();
        if (entrada.isEmpty()) {
            System.out.println("No se ingresó ningún carácter.");
        } else {
            String[] salida = new String[1];
            clasificarCaracter(entrada.charAt(0), salida);
            System.out.println("El carácter '" + entrada.charAt(0) + "' es: " + salida[0]);
        }
        sc.close();
    }
}
