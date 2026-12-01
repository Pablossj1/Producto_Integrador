/// <summary>
/// Problema 88: Dado un carácter devolver su código ASCII.
/// </summary>
using System;

namespace FundamentosProgramacion.Capitulo08
{
    class Problema88
    {
        static void Main(string[] args)
        {
            Console.Write("Caracter: ");
            string s = Console.ReadLine() ?? " ";
            char c = s.Length > 0 ? s[0] : ' ';
            int a = (int) c;
            Console.WriteLine();
            Console.WriteLine($"ASCII: {a}");
        }
    }
}
