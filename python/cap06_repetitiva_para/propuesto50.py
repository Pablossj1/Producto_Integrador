"""
Propuesto 50: Obtenga la cantidad de los números capicúas de n cifras.
"""

def main():
    n = int(input("Cantidad de cifras (n): "))
    cantidad = 0
    if n >= 1:
        inicio = 10 ** (n - 1)
        fin = (10 ** n) - 1
        for num in range(inicio, fin + 1):
            temp = num
            inv = 0
            while temp > 0:
                inv = inv * 10 + (temp % 10)
                temp //= 10
            if inv == num:
                cantidad += 1
    print(f"\nCantidad de numeros capicuas de {n} cifras: {cantidad}")


if __name__ == '__main__':
    main()
