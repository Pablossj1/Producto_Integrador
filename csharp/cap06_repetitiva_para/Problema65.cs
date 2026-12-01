namespace FundamentosProgramacion.cap06_repetitiva_para
{
/// <summary>
/// Problema 65: Dado un rango numérico entero, obtener cantidad de positivos y negativos que existen en el rango.
/// </summary>
using System;

public class Problema65 {
    public static void Main(string[] args) {
        Console.Write("Num. Inicial: ");
        int ni = int.Parse(Console.ReadLine() ?? "0");
        Console.Write("Num. Final: ");
        int nf = int.Parse(Console.ReadLine() ?? "0");
        int cp = 0, cn = 0;
        for (int i = ni; i <= nf; i++) {
            if (i != 0) {
                if (i < 0) {
                    cn += 1;
                } else {
                    cp += 1;
                }
            }
        }
        Console.WriteLine($"\nCant. Positivo: {cp}");
        Console.WriteLine($"Cant. Negativo: {cn}");
    }
}
}
