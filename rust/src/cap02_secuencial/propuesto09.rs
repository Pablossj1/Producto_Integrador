//! Propuesto 9: Área y perímetro de un rectángulo

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let base: f64 = read_line("Ingrese la base del rectángulo: ").parse().unwrap_or(0.0);
    let altura: f64 = read_line("Ingrese la altura del rectángulo: ").parse().unwrap_or(0.0);
    let area = base * altura;
    let perimetro = 2.0 * (base + altura);
    println!("Área: {:.2}", area);
    println!("Perímetro: {:.2}", perimetro);
}
