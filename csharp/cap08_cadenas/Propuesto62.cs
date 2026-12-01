/// <summary>
/// Propuesto 62: Invertir un nombre
/// </summary>
using System;

namespace FundamentosProgramacion.cap08_cadenas
{
    public class Propuesto62
    {
        static void Main(string[] args)
        {
            Console.Write("Ingrese un nombre: ");
            string nombre = Console.ReadLine() ?? "";
            char[] arreglo = nombre.ToCharArray();
            Array.Reverse(arreglo);
            string invertido = new string(arreglo);
            Console.WriteLine($"Nombre invertido: {invertido}");
        }
    }
}
