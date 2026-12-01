/// <summary>
/// Problema 93: Determine cuántas veces se repite una letra en una frase dada.
/// </summary>
using System;

namespace FundamentosProgramacion.Capitulo08
{
    class Problema93
    {
        static void Main(string[] args)
        {
            Console.Write("Frase: ");
            string f = Console.ReadLine() ?? "";
            Console.Write("Letra: ");
            string l = Console.ReadLine() ?? "";
            char target = char.ToUpper(l.Length > 0 ? l[0] : ' ');
            int c = 0;
            for (int i = 0; i <= f.Length - 1; i++)
            {
                if (char.ToUpper(f[i]) == target)
                {
                    c++;
                }
            }
            Console.WriteLine();
            Console.WriteLine($"Cantidad: {c}");
        }
    }
}
