//! Problema 8: Calcular el interés compuesto generado por un capital depositado.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let c: f64 = read_line("Capital: ").parse().unwrap_or(0.0);
    let r: f64 = read_line("Tasa de interes: ").parse().unwrap_or(0.0);
    let t: f64 = read_line("Tiempo: ").parse().unwrap_or(0.0);
    let m = (1.0 + r / 100.0).powf(t) * c;
    let i = m - c;
    println!("\nInteres: {:.2}", i);
    println!("Monto: {:.2}", m);
}
