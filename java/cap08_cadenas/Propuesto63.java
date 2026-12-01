package cap08_cadenas;

/**
 * Propuesto 63: Reemplazar espacios en blanco por asteriscos
 */
import java.util.Scanner;

public class Propuesto63 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese una frase: ");
        String frase = sc.nextLine();
        String resultado = frase.replace(' ', '*');
        System.out.println("Resultado: " + resultado);
        sc.close();
    }
}
