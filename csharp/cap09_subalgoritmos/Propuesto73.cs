/// <summary>
/// Propuesto 73: Etapa de la vida según la edad usando un procedimiento
/// </summary>
using System;

namespace FundamentosProgramacion.cap09_subalgoritmos
{
    public class Propuesto73
    {
        static void Etapa(int edad, out string etapaVida)
        {
            if (edad < 0) etapaVida = "Edad inválida";
            else if (edad <= 2) etapaVida = "Bebé";
            else if (edad <= 5) etapaVida = "Niño";
            else if (edad <= 12) etapaVida = "Puber";
            else if (edad <= 18) etapaVida = "Adolescente";
            else if (edad <= 25) etapaVida = "Joven";
            else if (edad <= 60) etapaVida = "Adulto";
            else etapaVida = "Anciano";
        }

        static void Main(string[] args)
        {
            Console.Write("Ingrese la edad de la persona: ");
            int edad = int.Parse(Console.ReadLine() ?? "0");
            Etapa(edad, out string etapaVida);
            Console.WriteLine($"Etapa de la vida: {etapaVida}");
        }
    }
}
