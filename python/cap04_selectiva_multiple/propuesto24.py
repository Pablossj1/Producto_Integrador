"""
Propuesto 24: Dado el número de un canal de televisión, determine cuál es el nombre del canal.
"""

def main():
    canal = int(input("Numero de canal (2, 4, 5, 7, 9, 13): "))
    canales = {
        2: "Latina",
        4: "America TV",
        5: "Panamericana",
        7: "TV Peru",
        9: "ATV",
        13: "Global TV"
    }
    nombre = canales.get(canal, "Canal desconocido")
    print(f"\nCanal: {nombre}")

if __name__ == '__main__':
    main()
