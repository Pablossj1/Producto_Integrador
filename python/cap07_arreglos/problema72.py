"""
Problema 72: Dados 5 números, obtener el número mayor.
"""

def main():
    n = [0] * 5
    for i in range(5):
        n[i] = int(input(f"Numero {i + 1}: "))
    m = n[0]
    for i in range(5):
        if n[i] > m:
            m = n[i]
    print()
    print(f"Mayor: {m}")

if __name__ == '__main__':
    main()
