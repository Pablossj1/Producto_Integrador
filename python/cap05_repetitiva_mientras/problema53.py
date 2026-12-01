"""
Problema 53: Dado un número, determine si se trata de un número primo (Mientras).
"""

def main():
    n = int(input("Numero: "))
    flag = True
    i = 2
    while i <= n // 2:
        if n % i == 0:
            flag = False
            break
        i += 1

    if flag and n > 1:
        r = "ES PRIMO"
    else:
        r = "NO ES PRIMO"
    print(f"\nRespuesta: {r}")

if __name__ == "__main__":
    main()
