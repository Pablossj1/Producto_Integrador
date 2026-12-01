"""
Problema 19: Un restaurante ofrece descuento del 10% hasta S/.100.00 y 20% para consumos mayores. Impuesto 19%.
"""

def main():
    D1 = 0.1
    D2 = 0.2
    IGV = 0.19
    c = float(input("Consumo: "))
    if c <= 100:
        m_d = c * D1
    else:
        m_d = c * D2
    m_igv = (c - m_d) * IGV
    p = c - m_d + m_igv
    print(f"\nMonto descuento: {m_d}")
    print(f"Impuesto IGV: {m_igv}")
    print(f"Importe a pagar: {p}")

if __name__ == "__main__":
    main()
