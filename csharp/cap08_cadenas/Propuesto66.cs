/// <summary>
/// Propuesto 66: Determinar si una palabra es palíndromo
/// </summary>
using System;

namespace FundamentosProgramacion.cap08_cadenas
{
    public class Propuesto66
    {
        static void Main(string[] args)
        {
            Console.Write("Ingrese una palabra: ");
            string palabra = (Console.ReadLine() ?? "").Trim();
            string limpia = palabra.ToLower();
            char[] arr = limpia.ToCharArray();
            Array.Reverse(arr);
            string invertida = new string(arr);

            if (limpia.Length > 0 && limpia == invertida)
                Console.WriteLine($"La palabra '{palabra}' ES palíndromo.");
            else
                Console.WriteLine($"La palabra '{palabra}' NO es palíndromo.");
        }
    }
}
