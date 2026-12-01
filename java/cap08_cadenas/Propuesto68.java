package cap08_cadenas;

/**
 * Propuesto 68: Determinar cuántas palabras se repiten en una frase
 */
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Propuesto68 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese una frase: ");
        String frase = sc.nextLine().trim();
        Map<String, Integer> frecuencias = new HashMap<>();

        if (!frase.isEmpty()) {
            String[] palabras = frase.toLowerCase().split("\\s+");
            for (String p : palabras) {
                frecuencias.put(p, frecuencias.getOrDefault(p, 0) + 1);
            }
        }

        int repetidas = 0;
        for (int count : frecuencias.values()) {
            if (count > 1) {
                repetidas++;
            }
        }

        System.out.println("Cantidad de palabras que se repiten: " + repetidas);
        sc.close();
    }
}
