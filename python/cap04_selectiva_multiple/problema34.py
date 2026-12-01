"""
Problema 34: Importe de examen de admisión según colegio (N/P) y nivel (A/B/C).
"""

def main():
    c = input("Colegio: ").strip().upper()
    n = input("Nivel: ").strip().upper()
    mp = 0
    if c == 'N':
        if n == 'A':
            mp = 300
        elif n == 'B':
            mp = 200
        elif n == 'C':
            mp = 100
    elif c == 'P':
        if n == 'A':
            mp = 400
        elif n == 'B':
            mp = 300
        elif n == 'C':
            mp = 200
    print(f"\nMonto a pagar: {mp}")

if __name__ == "__main__":
    main()
