"""
Problema 12: Determinar si un número entero es positivo, negativo o neutro.
"""

def main():
    n = int(input("Numero: "))
    if n > 0:
        r = "POSITIVO"
    elif n < 0:
        r = "NEGATIVO"
    else:
        r = "NEUTRO"
    print(f"\nResultado: {r}")

if __name__ == "__main__":
    main()
