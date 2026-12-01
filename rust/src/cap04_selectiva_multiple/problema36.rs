//! Problema 36: Precio a pagar según producto (1..3) y calidad (1..3).

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let c: i32 = read_line("Calidad: ").parse().unwrap_or(0);
    let p: i32 = read_line("Producto: ").parse().unwrap_or(0);
    let precio = match (c, p) {
        (1, 1) => 5000,
        (1, 2) => 4500,
        (1, 3) => 4000,
        (2, 1) => 4500,
        (2, 2) => 4000,
        (2, 3) => 3500,
        (3, 1) => 4000,
        (3, 2) => 3500,
        (3, 3) => 3000,
        _ => 0,
    };
    println!("\nPrecio: {}", precio);
}
