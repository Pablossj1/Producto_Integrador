"""
Problema 14: Determinar si un número es múltiplo de 3 y 5.
"""

def main():
    n = int(input("Numero: "))
    if n % 3 == 0 and n % 5 == 0:
        r = "SI ES MULTIPLO DE 3 Y 5"
    else:
        r = "NO ES MULTIPLO DE 3 Y 5"
    print(f"\nResultado: {r}")

if __name__ == "__main__":
    main()
