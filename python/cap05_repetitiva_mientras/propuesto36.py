"""
Propuesto 36: Dado un número entero, determinar cuál es el porcentaje de dígitos pares, impares y neutros (0).
"""

def main():
    n = int(input("Numero entero: "))
    temp = abs(n)
    pares = 0
    impares = 0
    neutros = 0

    if temp == 0:
        neutros = 1
    else:
        while temp > 0:
            dig = temp % 10
            if dig == 0:
                neutros += 1
            elif dig % 2 == 0:
                pares += 1
            else:
                impares += 1
            temp //= 10

    total = pares + impares + neutros
    print(f"\nPorcentaje de digitos pares: {pares * 100.0 / total:.2f}%")
    print(f"Porcentaje de digitos impares: {impares * 100.0 / total:.2f}%")
    print(f"Porcentaje de digitos neutros (0): {neutros * 100.0 / total:.2f}%")

if __name__ == '__main__':
    main()
