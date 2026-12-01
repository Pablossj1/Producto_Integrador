namespace FundamentosProgramacion.cap06_repetitiva_para
{
/// <summary>
/// Problema 59: Obtener la cantidad de los primeros N números múltiplos de 5 (Para).
/// </summary>
using System;

public class Problema59 {
    public static void Main(string[] args) {
        Console.Write("Numero: ");
        int n = int.Parse(Console.ReadLine() ?? "0");
        int c = 0;
        for (int i = 1; i <= n; i += 5) {
            c += 1;
        }
        Console.WriteLine($"\nCantidad: {c}");
    }
}
}
