/// <summary>
/// Problema 90: Dado un carácter, determine si es una letra, número o símbolo.
/// </summary>
using System;

namespace FundamentosProgramacion.Capitulo08
{
    class Problema90
    {
        static void Main(string[] args)
        {
            Console.Write("Caracter: ");
            string s = Console.ReadLine() ?? " ";
            char c = char.ToUpper(s.Length > 0 ? s[0] : ' ');
            int a = (int) c;
            string r;
            if (a >= 48 && a <= 57)
            {
                r = "ES NUMERO";
            }
            else if (a >= 65 && a <= 90)
            {
                r = "ES LETRA";
            }
            else
            {
                r = "ES SIMBOLO";
            }
            Console.WriteLine();
            Console.WriteLine($"Resultado: {r}");
        }
    }
}
