"""
Propuesto 14: Doble si es positivo, triple si es negativo y cero si es neutro
"""

def main():
    n = int(input("Ingrese un número entero: "))
    if n > 0:
        resultado = n * 2
    elif n < 0:
        resultado = n * 3
    else:
        resultado = 0
    print(f"Resultado: {resultado}")


if __name__ == '__main__':
    main()
