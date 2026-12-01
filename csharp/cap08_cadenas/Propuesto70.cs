/// <summary>
/// Propuesto 70: Desencriptar una frase restando 2 posiciones ASCII
/// </summary>
using System;
using System.Text;

namespace FundamentosProgramacion.cap08_cadenas
{
    public class Propuesto70
    {
        static void Main(string[] args)
        {
            Console.Write("Ingrese la frase encriptada: ");
            string frase = Console.ReadLine() ?? "";
            StringBuilder sb = new StringBuilder();
            foreach (char c in frase)
            {
                sb.Append((char)(c - 2));
            }
            Console.WriteLine($"Frase desencriptada: {sb}");
        }
    }
}
