package cap04_selectiva_multiple;

/**
 * Propuesto 27: Obtenga el nombre del estado civil según código: 0=Soltero, 1=Casado, 2=Divorciado, 3=Viudo.
 */
import java.util.Scanner;

public class Propuesto27 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Codigo de estado civil (0-3): ");
        int codigo = scanner.nextInt();
        String estado;
        switch (codigo) {
            case 0: estado = "Soltero"; break;
            case 1: estado = "Casado"; break;
            case 2: estado = "Divorciado"; break;
            case 3: estado = "Viudo"; break;
            default: estado = "Codigo invalido"; break;
        }
        System.out.println("\nEstado civil: " + estado);
        scanner.close();
    }
}
