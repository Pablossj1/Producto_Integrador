/// <summary>
/// Propuesto 69: Encriptar una frase sumando 2 posiciones ASCII
/// </summary>
using System;
using System.Text;

namespace FundamentosProgramacion.cap08_cadenas
{
    public class Propuesto69
    {
        static void Main(string[] args)
        {
            Console.Write("Ingrese la frase a encriptar: ");
            string frase = Console.ReadLine() ?? "";
            StringBuilder sb = new StringBuilder();
            foreach (char c in frase)
            {
                sb.Append((char)(c + 2));
            }
            Console.WriteLine($"Frase encriptada: {sb}");
        }
    }
}
