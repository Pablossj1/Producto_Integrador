namespace FundamentosProgramacion.cap06_repetitiva_para
{
/// <summary>
/// Problema 58: Dado un rango de números enteros, obtener la cantidad de números pares que contiene (Para).
/// </summary>
using System;

public class Problema58 {
    public static void Main(string[] args) {
        Console.Write("Num. Inicial: ");
        int ni = int.Parse(Console.ReadLine() ?? "0");
        Console.Write("Num. Final: ");
        int nf = int.Parse(Console.ReadLine() ?? "0");
        ni += 1;
        nf -= 1;
        int cp = 0;
        for (int i = ni; i <= nf; i++) {
            if (i % 2 == 0) {
                cp += 1;
            }
        }
        Console.WriteLine($"\nCant. Pares: {cp}");
    }
}
}
