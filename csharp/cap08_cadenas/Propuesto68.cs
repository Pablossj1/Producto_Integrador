/// <summary>
/// Propuesto 68: Determinar cuántas palabras se repiten en una frase
/// </summary>
using System;
using System.Collections.Generic;

namespace FundamentosProgramacion.cap08_cadenas
{
    public class Propuesto68
    {
        static void Main(string[] args)
        {
            Console.Write("Ingrese una frase: ");
            string frase = Console.ReadLine() ?? "";
            string[] palabras = frase.ToLower().Split(new[] { ' ', '\t' }, StringSplitOptions.RemoveEmptyEntries);
            Dictionary<string, int> frecuencias = new Dictionary<string, int>();

            foreach (string p in palabras)
            {
                if (frecuencias.ContainsKey(p))
                    frecuencias[p]++;
                else
                    frecuencias[p] = 1;
            }

            int repetidas = 0;
            foreach (var par in frecuencias)
            {
                if (par.Value > 1)
                    repetidas++;
            }

            Console.WriteLine($"Cantidad de palabras que se repiten: {repetidas}");
        }
    }
}
