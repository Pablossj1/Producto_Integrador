//! Propuesto 6: Área y perímetro de un cuadrado

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let lado: f64 = read_line("Ingrese el lado del cuadrado: ").parse().unwrap_or(0.0);
    let area = lado * lado;
    let perimetro = 4.0 * lado;
    println!("Área: {:.2}", area);
    println!("Perímetro: {:.2}", perimetro);
}
