"""
Problema 70: Dado un número y un divisor, determine cuál es el número múltiplo antecesor al número ingresado.
"""

def main():
    n = int(input("Numero: "))
    d = int(input("Divisor: "))
    r = 0
    for i in range(n - 1, 0, -1):
        if i % d == 0:
            r = i
            break
    print(f"\nRespuesta: {r}")

if __name__ == "__main__":
    main()
