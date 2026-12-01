"""
Propuesto 10: Convertir grados sexagesimales a centesimales
"""

def main():
    s = float(input("Ingrese los grados sexagesimales: "))
    c = s * 10.0 / 9.0
    print(f"Grados centesimales: {c:.4f}")


if __name__ == '__main__':
    main()
