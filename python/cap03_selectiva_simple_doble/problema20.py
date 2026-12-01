"""
Problema 20: Escala de consumo en restaurante: hasta 100 (10%), mayor a 100 (20%), mayor a 200 (30%).
"""

def main():
    D1 = 0.1
    D2 = 0.2
    D3 = 0.3
    IGV = 0.19
    c = float(input("Consumo: "))
    if c > 200:
        m_d = c * D3
    elif c > 100:
        m_d = c * D2
    else:
        m_d = c * D1
    m_igv = (c - m_d) * IGV
    p = c - m_d + m_igv
    print(f"\nMonto descuento: {m_d}")
    print(f"Impuesto IGV: {m_igv}")
    print(f"Importe a pagar: {p}")

if __name__ == "__main__":
    main()
