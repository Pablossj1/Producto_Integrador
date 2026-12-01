//! Problema 52: Determine si un número es capicúa o no (Mientras).

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let n: i32 = read_line("Numero: ").parse().unwrap_or(0);
    let mut t = n;
    let mut i = 0;
    while t > 0 {
        let d = t % 10;
        t /= 10;
        i = i * 10 + d;
    }
    let r = if n == i {
        "ES CAPICUA"
    } else {
        "NO ES CAPICUA"
    };
    println!("\nResultado: {}", r);
}
