"""
Problema 92: Según las siguientes especificaciones, genere un código basado en el nombre ingresado. 1.er carácter del código: Primer carácter del nombre. 2.o carácter del código: Tercer carácter del nombre. 3.er carácter del código: Último carácter del nombre. 4.o carácter del código: Cantidad de caracteres del nombre.
"""

def main():
    n = input("Nombre: ")
    p = n[0] if len(n) >= 1 else ""
    t = n[2] if len(n) >= 3 else ""
    u = n[-1] if len(n) >= 1 else ""
    c = (p + t + u + str(len(n))).upper()
    print()
    print(f"Codigo: {c}")

if __name__ == '__main__':
    main()
