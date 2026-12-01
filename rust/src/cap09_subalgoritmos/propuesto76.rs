//! Propuesto 76: Área de un rectángulo usando una función

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

fn area_rectangulo(base: f64, altura: f64) -> f64 {
    base * altura
}

pub fn main() {
    let base: f64 = read_line("Ingrese la base del rectángulo: ").parse().unwrap_or(0.0);
    let altura: f64 = read_line("Ingrese la altura del rectángulo: ").parse().unwrap_or(0.0);
    let area = area_rectangulo(base, altura);
    println!("Área del rectángulo: {:.2}", area);
}
