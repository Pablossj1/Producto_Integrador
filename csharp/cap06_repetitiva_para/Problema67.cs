namespace FundamentosProgramacion.cap06_repetitiva_para
{
/// <summary>
/// Problema 67: Crear un algoritmo para hallar el factorial de un número (Para).
/// </summary>
using System;

public class Problema67 {
    public static void Main(string[] args) {
        Console.Write("Numero: ");
        int n = int.Parse(Console.ReadLine() ?? "0");
        int f = 1;
        for (int i = 1; i <= n; i++) {
            f *= i;
        }
        Console.WriteLine($"\nFactorial: {f}");
    }
}
}
