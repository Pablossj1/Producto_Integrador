/// <summary>
/// Propuesto 75: Clasificar un carácter usando un procedimiento
/// </summary>
using System;

namespace FundamentosProgramacion.cap09_subalgoritmos
{
    public class Propuesto75
    {
        static void ClasificarCaracter(char c, out string tipo)
        {
            char lower = char.ToLower(c);
            if ("aeiou".IndexOf(lower) >= 0)
                tipo = "Vocal";
            else if (char.IsUpper(c))
                tipo = "Letra mayúscula";
            else if (char.IsLower(c))
                tipo = "Letra minúscula";
            else if (char.IsDigit(c))
                tipo = "Número";
            else
                tipo = "Símbolo";
        }

        static void Main(string[] args)
        {
            Console.Write("Ingrese un carácter: ");
            string entrada = Console.ReadLine() ?? "";
            if (entrada.Length == 0)
            {
                Console.WriteLine("No se ingresó ningún carácter.");
                return;
            }
            ClasificarCaracter(entrada[0], out string tipo);
            Console.WriteLine($"El carácter '{entrada[0]}' es: {tipo}");
        }
    }
}
