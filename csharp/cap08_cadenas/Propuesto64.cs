/// <summary>
/// Propuesto 64: Determinar si una letra está en minúscula o mayúscula
/// </summary>
using System;

namespace FundamentosProgramacion.cap08_cadenas
{
    public class Propuesto64
    {
        static void Main(string[] args)
        {
            Console.Write("Ingrese una letra: ");
            string entrada = Console.ReadLine() ?? "";
            if (entrada.Length == 0)
            {
                Console.WriteLine("No se ingresó ningún carácter.");
                return;
            }
            char letra = entrada[0];
            if (char.IsUpper(letra))
            {
                Console.WriteLine($"La letra '{letra}' está en MAYÚSCULA.");
            }
            else if (char.IsLower(letra))
            {
                Console.WriteLine($"La letra '{letra}' está en minúscula.");
            }
            else
            {
                Console.WriteLine($"El carácter '{letra}' no es una letra.");
            }
        }
    }
}
