"""
Propuesto 49: Obtenga la cantidad de los números primos de n cifras.
"""

def main():
    n = int(input("Cantidad de cifras (n): "))
    cantidad = 0
    if n >= 1:
        inicio = 10 ** (n - 1)
        fin = (10 ** n) - 1
        for num in range(inicio, fin + 1):
            if num >= 2:
                es_primo = True
                d = 2
                while d * d <= num:
                    if num % d == 0:
                        es_primo = False
                        break
                    d += 1
                if es_primo:
                    cantidad += 1
    print(f"\nCantidad de numeros primos de {n} cifras: {cantidad}")


if __name__ == '__main__':
    main()
