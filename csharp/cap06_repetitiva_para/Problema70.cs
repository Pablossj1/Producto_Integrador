namespace FundamentosProgramacion.cap06_repetitiva_para
{
/// <summary>
/// Problema 70: Dado un número y un divisor, determine cuál es el número múltiplo antecesor al número ingresado.
/// </summary>
using System;

public class Problema70 {
    public static void Main(string[] args) {
        Console.Write("Numero: ");
        int n = int.Parse(Console.ReadLine() ?? "0");
        Console.Write("Divisor: ");
        int d = int.Parse(Console.ReadLine() ?? "1");
        int r = 0;
        for (int i = n - 1; i >= 1; i--) {
            if (i % d == 0) {
                r = i;
                break;
            }
        }
        Console.WriteLine($"\nRespuesta: {r}");
    }
}
}
