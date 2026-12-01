"""
Problema 10: Crear un programa que permita convertir una cantidad de segundos en horas, minutos y segundos.
"""

def main():
    HORA = 3600
    MINUTO = 60
    t = int(input("Tiempo en segundos: "))
    h = t // HORA
    t = t % HORA
    m = t // MINUTO
    s = t % MINUTO
    print(f"\nHora: {h}")
    print(f"Minuto: {m}")
    print(f"Segundo: {s}")

if __name__ == "__main__":
    main()
