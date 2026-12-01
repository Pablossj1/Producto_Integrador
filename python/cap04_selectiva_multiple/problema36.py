"""
Problema 36: Precio a pagar según producto (1..3) y calidad (1..3).
"""

def main():
    c = int(input("Calidad: "))
    p = int(input("Producto: "))
    precios = {
        (1, 1): 5000, (1, 2): 4500, (1, 3): 4000,
        (2, 1): 4500, (2, 2): 4000, (2, 3): 3500,
        (3, 1): 4000, (3, 2): 3500, (3, 3): 3000
    }
    precio = precios.get((c, p), 0)
    print(f"\nPrecio: {precio}")

if __name__ == "__main__":
    main()
