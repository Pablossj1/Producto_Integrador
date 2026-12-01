"""
Problema 68: Determine si un número es primo (Para).
"""

def main():
    n = int(input("Numero: "))
    flag = True
    for i in range(2, (n // 2) + 1):
        if n % i == 0:
            flag = False
            break

    if flag and n > 1:
        r = "ES PRIMO"
    else:
        r = "NO ES PRIMO"
    print(f"\nRespuesta: {r}")

if __name__ == "__main__":
    main()
