"""
Problema 8: Calcular el interés compuesto generado por un capital depositado.
"""

def main():
    c = float(input("Capital: "))
    r = float(input("Tasa de interes: "))
    t = float(input("Tiempo: "))
    m = ((1 + r / 100.0) ** t) * c
    i = m - c
    print(f"\nInteres: {i:.2f}")
    print(f"Monto: {m:.2f}")

if __name__ == "__main__":
    main()
