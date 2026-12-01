"""
Problema 26: Al ingresar un número entre 1 y 4, devolver la estación del año.
"""

def main():
    n = int(input("Numero: "))
    estaciones = {1: "VERANO", 2: "OTOÑO", 3: "INVIERNO", 4: "PRIMAVERA"}
    e = estaciones.get(n, "")
    print(f"\nEstacion: {e}")

if __name__ == "__main__":
    main()
