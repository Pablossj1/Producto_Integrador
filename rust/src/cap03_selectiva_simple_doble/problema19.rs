//! Problema 19: Un restaurante ofrece descuento del 10% hasta S/.100.00 y 20% para consumos mayores. Impuesto 19%.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    const D1: f32 = 0.1;
    const D2: f32 = 0.2;
    const IGV: f32 = 0.19;
    let c: f32 = read_line("Consumo: ").parse().unwrap_or(0.0);
    let m_d = if c <= 100.0 { c * D1 } else { c * D2 };
    let m_igv = (c - m_d) * IGV;
    let p = c - m_d + m_igv;
    println!("\nMonto descuento: {}", m_d);
    println!("Impuesto IGV: {}", m_igv);
    println!("Importe a pagar: {}", p);
}
