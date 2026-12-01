//! Problema 56: Obtener la suma de los primeros N números naturales positivos (Para).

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
    let mut s = 0;
    for i in 1..=n {
        s += i;
    }
    println!("\nSuma: {}", s);
}
