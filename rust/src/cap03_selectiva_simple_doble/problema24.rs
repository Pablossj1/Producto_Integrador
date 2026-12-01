//! Problema 24: Elabore un algoritmo que obtenga las raíces reales de una ecuación de segundo grado.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let a: f64 = read_line("a: ").parse().unwrap_or(0.0);
    let b: f64 = read_line("b: ").parse().unwrap_or(0.0);
    let c: f64 = read_line("c: ").parse().unwrap_or(0.0);

    let d = b.powi(2) - 4.0 * a * c;
    let (x1, x2) = if a != 0.0 && d >= 0.0 {
        (
            (-b + d.sqrt()) / (2.0 * a),
            (-b - d.sqrt()) / (2.0 * a),
        )
    } else {
        (0.0, 0.0)
    };
    println!("\nx1: {}", x1);
    println!("x2: {}", x2);
}
