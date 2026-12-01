//! Propuesto 71: Área y perímetro de un cuadrado usando un procedimiento

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

fn cuadrado(lado: f64, area: &mut f64, perimetro: &mut f64) {
    *area = lado * lado;
    *perimetro = 4.0 * lado;
}

pub fn main() {
    let lado: f64 = read_line("Ingrese el lado del cuadrado: ").parse().unwrap_or(0.0);
    let mut area = 0.0;
    let mut perimetro = 0.0;
    cuadrado(lado, &mut area, &mut perimetro);
    println!("Área: {:.2}", area);
    println!("Perímetro: {:.2}", perimetro);
}
