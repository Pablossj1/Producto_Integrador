/// <summary>
/// Problema 87: Ingrese su nombre y apellido, y obtenga esa información en mayúscula y separada por una coma: XXXXX, XXXXX.
/// </summary>
using System;

namespace FundamentosProgramacion.Capitulo08
{
    class Problema87
    {
        static void Main(string[] args)
        {
            Console.Write("Nombre: ");
            string nom = Console.ReadLine() ?? "";
            Console.Write("Apellido: ");
            string ape = Console.ReadLine() ?? "";
            string nomape = (nom + ", " + ape).ToUpper();
            Console.WriteLine();
            Console.WriteLine($"Nombre y Apellido: {nomape}");
        }
    }
}
