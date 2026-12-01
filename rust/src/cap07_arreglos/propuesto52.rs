//! Propuesto 52: Dados 4 números, almacénelos en un vector, obtenga el número mayor y menor.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let mut v = [0.0f64; 4];
    for i in 0..4 {
        v[i] = read_line(&format!("Numero {}: ", i + 1)).parse().unwrap_or(0.0);
    }
    let mut mayor = v[0];
    let mut menor = v[0];
    for i in 1..4 {
        if v[i] > mayor {
            mayor = v[i];
        }
        if v[i] < menor {
            menor = v[i];
        }
    }
    println!("\nMayor: {}", mayor);
    println!("Menor: {}", menor);
}
