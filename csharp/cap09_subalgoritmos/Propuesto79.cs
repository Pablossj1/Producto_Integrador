/// <summary>
/// Propuesto 79: Determinar si una palabra es palíndromo usando una función
/// </summary>
using System;

namespace FundamentosProgramacion.cap09_subalgoritmos
{
    public class Propuesto79
    {
        static bool EsPalindromo(string palabra)
        {
            string limpia = palabra.Trim().ToLower();
            char[] arr = limpia.ToCharArray();
            Array.Reverse(arr);
            return limpia.Length > 0 && limpia == new string(arr);
        }

        static void Main(string[] args)
        {
            Console.Write("Ingrese una palabra: ");
            string palabra = (Console.ReadLine() ?? "").Trim();
            if (EsPalindromo(palabra))
                Console.WriteLine($"La palabra '{palabra}' ES palíndromo.");
            else
                Console.WriteLine($"La palabra '{palabra}' NO es palíndromo.");
        }
    }
}
