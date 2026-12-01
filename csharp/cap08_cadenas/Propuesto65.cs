/// <summary>
/// Propuesto 65: Determinar si una palabra existe en una frase
/// </summary>
using System;

namespace FundamentosProgramacion.cap08_cadenas
{
    public class Propuesto65
    {
        static void Main(string[] args)
        {
            Console.Write("Ingrese una frase: ");
            string frase = Console.ReadLine() ?? "";
            Console.Write("Ingrese la palabra a buscar: ");
            string palabra = (Console.ReadLine() ?? "").Trim();

            string[] palabras = frase.Split(new[] { ' ', '\t' }, StringSplitOptions.RemoveEmptyEntries);
            bool existe = false;
            foreach (string p in palabras)
            {
                if (string.Equals(p, palabra, StringComparison.OrdinalIgnoreCase))
                {
                    existe = true;
                    break;
                }
            }

            if (existe)
                Console.WriteLine($"La palabra '{palabra}' SÍ existe en la frase.");
            else
                Console.WriteLine($"La palabra '{palabra}' NO existe en la frase.");
        }
    }
}
