/// <summary>
/// Problema 86: Dado un nombre, obtener la cantidad de caracteres que contiene.
/// </summary>
using System;

namespace FundamentosProgramacion.Capitulo08
{
    class Problema86
    {
        static void Main(string[] args)
        {
            Console.Write("Nombre: ");
            string nom = Console.ReadLine() ?? "";
            int can = nom.Length;
            Console.WriteLine();
            Console.WriteLine($"Cantidad: {can}");
        }
    }
}
