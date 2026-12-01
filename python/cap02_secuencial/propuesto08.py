"""
Propuesto 8: Convertir grados Fahrenheit a Celsius y Kelvin
"""

def main():
    f = float(input("Ingrese la temperatura en grados Fahrenheit: "))
    c = (f - 32.0) * 5.0 / 9.0
    k = c + 273.15
    print(f"Celsius: {c:.2f} °C")
    print(f"Kelvin: {k:.2f} K")


if __name__ == '__main__':
    main()
