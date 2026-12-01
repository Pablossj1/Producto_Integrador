//! Propuesto 48: Calcule de cuántas formas se pueden ordenar n objetos (permutaciones = n!).

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let n: u64 = read_line("Cantidad de objetos (n): ").parse().unwrap_or(0);
    let mut perm: u64 = 1;
    for i in 1..=n {
        perm *= i;
    }
    println!("\nFormas de ordenar {} objetos ({}!): {}", n, n, perm);
}
