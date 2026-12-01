"""
Propuesto 7: Equivalente de horas en minutos y segundos
"""

def main():
    horas = float(input("Ingrese la cantidad de horas: "))
    minutos = horas * 60
    segundos = horas * 3600
    print(f"Minutos: {minutos:.2f}")
    print(f"Segundos: {segundos:.2f}")


if __name__ == '__main__':
    main()
