"""
Problema 33: Determinar facultad según puntaje de ingreso.
"""

def main():
    p = int(input("Puntaje: "))
    if 70 <= p <= 79:
        f = "CIENCIAS"
    elif 80 <= p <= 89:
        f = "INDUSTRIAL"
    elif 90 <= p <= 99:
        f = "ELECTRONICA"
    elif p >= 100:
        f = "SISTEMAS"
    else:
        f = "NINGUNA"
    print(f"\nFacultad: {f}")

if __name__ == "__main__":
    main()
