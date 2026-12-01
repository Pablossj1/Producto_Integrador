"""
Propuesto 20: Tipo de triángulo según sus lados
"""

def main():
    a = float(input("Ingrese la longitud del lado a: "))
    b = float(input("Ingrese la longitud del lado b: "))
    c = float(input("Ingrese la longitud del lado c: "))
    es_triangulo = (
        a > 0 and b > 0 and c > 0
        and abs(b - c) < a < b + c
        and abs(a - c) < b < a + c
        and abs(a - b) < c < a + b
    )
    if not es_triangulo:
        print("Las longitudes NO forman un triángulo.")
    elif a == b and b == c:
        print("Triángulo Equilátero")
    elif a == b or a == c or b == c:
        print("Triángulo Isósceles")
    else:
        print("Triángulo Escaleno")


if __name__ == '__main__':
    main()
