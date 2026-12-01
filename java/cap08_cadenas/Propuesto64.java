package cap08_cadenas;

/**
 * Propuesto 64: Determinar si una letra está en minúscula o mayúscula
 */
import java.util.Scanner;

public class Propuesto64 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese una letra: ");
        String entrada = sc.nextLine();
        if (entrada.isEmpty()) {
            System.out.println("No se ingresó ningún carácter.");
        } else {
            char letra = entrada.charAt(0);
            if (Character.isUpperCase(letra)) {
                System.out.println("La letra '" + letra + "' está en MAYÚSCULA.");
            } else if (Character.isLowerCase(letra)) {
                System.out.println("La letra '" + letra + "' está en minúscula.");
            } else {
                System.out.println("El carácter '" + letra + "' no es una letra.");
            }
        }
        sc.close();
    }
}
