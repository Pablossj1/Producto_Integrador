"""
Propuesto 6: Área y perímetro de un cuadrado
"""

def main():
    lado = float(input("Ingrese el lado del cuadrado: "))
    area = lado * lado
    perimetro = 4 * lado
    print(f"Área: {area:.2f}")
    print(f"Perímetro: {perimetro:.2f}")


if __name__ == '__main__':
    main()
