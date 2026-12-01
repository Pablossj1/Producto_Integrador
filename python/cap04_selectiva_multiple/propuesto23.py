"""
Propuesto 23: Dados los operadores aritméticos (+, -, * y /), devuelva el nombre del operador (Suma, Resta, Multiplicación, División).
"""

def main():
    op = input("Operador (+, -, *, /): ").strip()
    operadores = {
        "+": "Suma",
        "-": "Resta",
        "*": "Multiplicacion",
        "/": "Division"
    }
    nombre = operadores.get(op, "Operador invalido")
    print(f"\nNombre del operador: {nombre}")

if __name__ == '__main__':
    main()
