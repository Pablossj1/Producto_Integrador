//! Problema 5: Hallar la radicación de la raíz n-ésima de a, donde a y n pertenecen a Z+.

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
    let n: f64 = read_line("n: ").parse().unwrap_or(1.0);
    let r = a.powf(1.0 / n);
    println!("\nRadicacion: {:.2}", r);
}
