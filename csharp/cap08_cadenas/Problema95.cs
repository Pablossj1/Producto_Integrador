/// <summary>
/// Problema 95: Dada una frase, devuelva los espacios en blanco de la frase con *.
/// </summary>
using System;

namespace FundamentosProgramacion.Capitulo08
{
    class Problema95
    {
        static void Main(string[] args)
        {
            Console.Write("Frase: ");
            string f1 = Console.ReadLine() ?? "";
            string f2 = f1.Replace(' ', '*');
            Console.WriteLine();
            Console.WriteLine($"Frase encriptada: {f2}");
        }
    }
}
