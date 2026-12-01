/// <summary>
/// Problema 89: Al ingresar una letra determine si es una vocal.
/// </summary>
using System;

namespace FundamentosProgramacion.Capitulo08
{
    class Problema89
    {
        static void Main(string[] args)
        {
            Console.Write("Letra: ");
            string s = Console.ReadLine() ?? "";
            char l = char.ToUpper(s.Length > 0 ? s[0] : ' ');
            string r;
            if (l == 'A' || l == 'E' || l == 'I' || l == 'O' || l == 'U')
            {
                r = "ES VOCAL";
            }
            else
            {
                r = "NO ES VOCAL";
            }
            Console.WriteLine();
            Console.WriteLine($"Respuesta: {r}");
        }
    }
}
