"""
Propuesto 3: Descomponer milímetros en metros, decímetros, centímetros y milímetros
"""

def main():
    total_mm = int(input("Ingrese la cantidad de milímetros: "))
    metros = total_mm // 1000
    resto = total_mm % 1000
    decimetros = resto // 100
    resto %= 100
    centimetros = resto // 10
    milimetros = resto % 10
    print(f"Metros: {metros}")
    print(f"Decímetros: {decimetros}")
    print(f"Centímetros: {centimetros}")
    print(f"Milímetros: {milimetros}")


if __name__ == '__main__':
    main()
