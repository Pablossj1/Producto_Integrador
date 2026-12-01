"""
Propuesto 43: Dado un rango numérico entero positivo a y b, obtener la suma y la cantidad de los números pares, impares y múltiplos de 3.
"""

def main():
    a = int(input("Ingrese inicio del rango (a): "))
    b = int(input("Ingrese fin del rango (b): "))
    if a > b:
        a, b = b, a
    suma_pares = cant_pares = 0
    suma_impares = cant_impares = 0
    suma_mult3 = cant_mult3 = 0
    for i in range(a, b + 1):
        if i % 2 == 0:
            suma_pares += i
            cant_pares += 1
        else:
            suma_impares += i
            cant_impares += 1
        if i % 3 == 0:
            suma_mult3 += i
            cant_mult3 += 1
    print(f"\nPares       -> Cantidad: {cant_pares}, Suma: {suma_pares}")
    print(f"Impares     -> Cantidad: {cant_impares}, Suma: {suma_impares}")
    print(f"Multiplos 3 -> Cantidad: {cant_mult3}, Suma: {suma_mult3}")


if __name__ == '__main__':
    main()
