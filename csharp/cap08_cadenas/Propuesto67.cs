/// <summary>
/// Propuesto 67: Contar cuántas palabras palíndromos hay en una frase
/// </summary>
using System;

namespace FundamentosProgramacion.cap08_cadenas
{
    public class Propuesto67
    {
        static void Main(string[] args)
        {
            Console.Write("Ingrese una frase: ");
            string frase = Console.ReadLine() ?? "";
            string[] palabras = frase.Split(new[] { ' ', '\t' }, StringSplitOptions.RemoveEmptyEntries);
            int contador = 0;

            foreach (string p in palabras)
            {
                string limpia = p.ToLower();
                char[] arr = limpia.ToCharArray();
                Array.Reverse(arr);
                if (limpia == new string(arr))
                {
                    contador++;
                }
            }

            Console.WriteLine($"Cantidad de palabras palíndromos: {contador}");
        }
    }
}
