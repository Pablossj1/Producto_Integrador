"""
Problema 3: Dado el valor de venta de un producto, hallar el IGV (19 %) y el precio de venta.
"""

def main():
    vv = float(input("Valor de venta: "))
    igv = vv * 0.19
    pv = vv + igv
    print(f"\nIGV: {igv:.2f}")
    print(f"precio de venta: {pv:.2f}")

if __name__ == "__main__":
    main()
