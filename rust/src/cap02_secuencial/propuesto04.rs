//! Propuesto 4: Calcular c y d mediante fórmulas algebraicas

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let a: f64 = read_line("Ingrese el valor de a: ").parse().unwrap_or(0.0);
    let b: f64 = read_line("Ingrese el valor de b: ").parse().unwrap_or(0.0);
    let denom = a.powi(2) - b.powi(2);
    if denom == 0.0 {
        println!("Error: a^2 - b^2 no puede ser cero.");
        return;
    }
    let c = (4.0 * a.powi(4) + 3.0 * b * a + b.powi(2)) / denom;
    let d = (3.0 * c.powi(2) + a + b) / 4.0;
    println!("c = {:.4}", c);
    println!("d = {:.4}", d);
}
