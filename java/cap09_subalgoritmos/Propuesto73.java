package cap09_subalgoritmos;

/**
 * Propuesto 73: Etapa de la vida según la edad usando un procedimiento
 */
import java.util.Scanner;

public class Propuesto73 {
    public static void etapa(int edad, String[] salida) {
        if (edad < 0) {
            salida[0] = "Edad inválida";
        } else if (edad <= 2) {
            salida[0] = "Bebé";
        } else if (edad <= 5) {
            salida[0] = "Niño";
        } else if (edad <= 12) {
            salida[0] = "Puber";
        } else if (edad <= 18) {
            salida[0] = "Adolescente";
        } else if (edad <= 25) {
            salida[0] = "Joven";
        } else if (edad <= 60) {
            salida[0] = "Adulto";
        } else {
            salida[0] = "Anciano";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese la edad de la persona: ");
        int edad = sc.nextInt();
        String[] salida = new String[1];
        etapa(edad, salida);
        System.out.println("Etapa de la vida: " + salida[0]);
        sc.close();
    }
}
