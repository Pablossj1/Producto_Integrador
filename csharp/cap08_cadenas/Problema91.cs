/// <summary>
/// Problema 91: Se desea obtener los N primeros caracteres de un nombre.
/// </summary>
using System;

namespace FundamentosProgramacion.Capitulo08
{
    class Problema91
    {
        static void Main(string[] args)
        {
            Console.Write("Nombre: ");
            string n = Console.ReadLine() ?? "";
            Console.Write("Cantidad: ");
            int c = int.Parse(Console.ReadLine() ?? "0");
            int len = Math.Min(c, n.Length);
            string r = n.Substring(0, len);
            Console.WriteLine();
            Console.WriteLine($"Respuesta: {r}");
        }
    }
}
