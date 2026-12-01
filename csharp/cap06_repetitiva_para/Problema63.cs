namespace FundamentosProgramacion.cap06_repetitiva_para
{
/// <summary>
/// Problema 63: Dados 2 números, diga si son amigos o no (Para).
/// </summary>
using System;

public class Problema63 {
    public static void Main(string[] args) {
        Console.Write("Numero 1: ");
        int n1 = int.Parse(Console.ReadLine() ?? "0");
        Console.Write("Numero 2: ");
        int n2 = int.Parse(Console.ReadLine() ?? "0");

        int s1 = 0, s2 = 0;
        for (int i = 1; i <= n1 / 2; i++) {
            if (n1 % i == 0) {
                s1 += i;
            }
        }
        for (int i = 1; i <= n2 / 2; i++) {
            if (n2 % i == 0) {
                s2 += i;
            }
        }

        string r;
        if (n1 == s2 && n2 == s1) {
            r = "SON AMIGOS";
        } else {
            r = "NO SON AMIGOS";
        }
        Console.WriteLine($"\nResultado: {r}");
    }
}
}
