//! Propuesto 18: Comparar dos números enteros a y b

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let a: i64 = read_line("Ingrese el primer número entero (a): ").parse().unwrap_or(0);
    let b: i64 = read_line("Ingrese el segundo número entero (b): ").parse().unwrap_or(0);
    if a > b {
        println!("a es mayor que b");
    } else if b > a {
        println!("b es mayor que a");
    } else {
        println!("a es igual a b");
    }
}
