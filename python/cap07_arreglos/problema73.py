"""
Problema 73: Dados 5 números y un divisor, determinar cuantos números múltiplos hay del divisor en los 5 números ingresados.
"""

def main():
    n = [0] * 5
    for i in range(5):
        n[i] = int(input(f"Numero {i + 1}: "))
    d = int(input("Divisor: "))
    c = 0
    for i in range(5):
        if n[i] % d == 0:
            c += 1
    print()
    print(f"Cantidad: {c}")

if __name__ == '__main__':
    main()
