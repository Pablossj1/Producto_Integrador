"""
Problema 69: Determine cuántos números primos hay en los primeros N números enteros positivos.
"""

def main():
    n = int(input("Numero: "))
    c = 0
    for i in range(2, n + 1):
        flag = True
        for j in range(2, (i // 2) + 1):
            if i % j == 0:
                flag = False
                break
        if flag:
            c += 1
    print(f"\nCantidad: {c}")

if __name__ == "__main__":
    main()
