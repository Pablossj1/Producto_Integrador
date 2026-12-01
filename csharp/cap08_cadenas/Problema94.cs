/// <summary>
/// Problema 94: Dada una frase, devolver la frase sin espacio en blancos.
/// </summary>
using System;

namespace FundamentosProgramacion.Capitulo08
{
    class Problema94
    {
        static void Main(string[] args)
        {
            Console.Write("Frase: ");
            string f1 = Console.ReadLine() ?? "";
            string f2 = f1.Replace(" ", "");
            Console.WriteLine();
            Console.WriteLine($"Frase sin espacios: {f2}");
        }
    }
}
