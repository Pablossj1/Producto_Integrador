package cap04_selectiva_multiple;

/**
 * Propuesto 29: Obtener ciudad que visitará según sexo y puntaje.
 */
import java.util.Scanner;

public class Propuesto29 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Sexo (M=Masculino, F=Femenino): ");
        String sexo = scanner.next().trim().toUpperCase();
        System.out.print("Puntaje: ");
        int puntaje = scanner.nextInt();

        String ciudad = "No aplica";
        switch (sexo) {
            case "M":
                if (puntaje >= 18 && puntaje <= 35) ciudad = "Arequipa";
                else if (puntaje >= 36 && puntaje <= 75) ciudad = "Cuzco";
                else if (puntaje > 75) ciudad = "Iquitos";
                break;
            case "F":
                if (puntaje >= 18 && puntaje <= 35) ciudad = "Cuzco";
                else if (puntaje >= 36 && puntaje <= 75) ciudad = "Iquitos";
                else if (puntaje > 75) ciudad = "Arequipa";
                break;
        }
        System.out.println("\nCiudad a visitar: " + ciudad);
        scanner.close();
    }
}
