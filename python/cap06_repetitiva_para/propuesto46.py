"""
Propuesto 46: Dada la cantidad de cifras y un divisor, determine cuántos números múltiplos existen del divisor con dichas cifras.
"""

def main():
    cifras = int(input("Cantidad de cifras: "))
    divisor = int(input("Divisor: "))
    cantidad = 0
    if cifras >= 1 and divisor != 0:
        inicio = 10 ** (cifras - 1)
        fin = (10 ** cifras) - 1
        for i in range(inicio, fin + 1):
            if i % divisor == 0:
                cantidad += 1
    print(f"\nCantidad de multiplos de {divisor} con {cifras} cifras: {cantidad}")


if __name__ == '__main__':
    main()
