"""
Problema 21: Al ingresar el valor de una temperatura, obtener el tipo de clima.
"""

def main():
    t = int(input("Temperatura: "))
    if t < 10:
        c = "FRIO"
    elif t <= 20:
        c = "NUBLADO"
    elif t <= 30:
        c = "CALOR"
    else:
        c = "TROPICAL"
    print(f"\nClima: {c}")

if __name__ == "__main__":
    main()
