namespace FundamentosProgramacion.cap06_repetitiva_para
{
/// <summary>
/// Problema 57: Dado un rango de números enteros, obtener la cantidad de números enteros que contiene (Para).
/// </summary>
using System;

public class Problema57 {
    public static void Main(string[] args) {
        Console.Write("Num. Inicial: ");
        int ni = int.Parse(Console.ReadLine() ?? "0");
        Console.Write("Num. Final: ");
        int nf = int.Parse(Console.ReadLine() ?? "0");
        ni += 1;
        nf -= 1;
        int c = 0;
        for (int i = ni; i <= nf; i++) {
            c += 1;
        }
        Console.WriteLine($"\nCantidad: {c}");
    }
}
}
