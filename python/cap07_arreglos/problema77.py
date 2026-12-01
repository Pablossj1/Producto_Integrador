"""
Problema 77: Ordene 4 números usando el método de ordenación por intercambio (burbuja).
"""

def main():
    n = [0] * 4
    for i in range(4):
        n[i] = int(input(f"Numero {i + 1}: "))
    ls = len(n) - 1
    for i in range(ls):
        for j in range(ls):
            if n[j] > n[j + 1]:
                tmp = n[j]
                n[j] = n[j + 1]
                n[j + 1] = tmp
    print()
    print("Ordenado")
    for i in range(4):
        print(f"Numero {i + 1}: {n[i]}")

if __name__ == '__main__':
    main()
