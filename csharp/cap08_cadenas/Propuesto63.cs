/// <summary>
/// Propuesto 63: Reemplazar espacios en blanco por asteriscos
/// </summary>
using System;

namespace FundamentosProgramacion.cap08_cadenas
{
    public class Propuesto63
    {
        static void Main(string[] args)
        {
            Console.Write("Ingrese una frase: ");
            string frase = Console.ReadLine() ?? "";
            string resultado = frase.Replace(' ', '*');
            Console.WriteLine($"Resultado: {resultado}");
        }
    }
}
