"""
Propuesto 33: Calcular la suma y el producto de los N primeros números naturales múltiplos de 3 (3, 6, 9, ..., 3*N).
"""

def main():
    n = int(input("Cantidad N de multiplos de 3: "))
    suma = 0
    producto = 1 if n > 0 else 0
    i = 1
    while i <= n:
        mult = 3 * i
        suma += mult
        producto *= mult
        i += 1

    print(f"\nSuma: {suma}")
    print(f"Producto: {producto}")

if __name__ == '__main__':
    main()
