//! Problema 51: Obtenga el cociente y el residuo de una división mediante restas sucesivas (Mientras).

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let mut n: i32 = read_line("Numerador: ").parse().unwrap_or(0);
    let d: i32 = read_line("Denominador: ").parse().unwrap_or(1);
    let mut c = 0;
    while n >= d {
        n -= d;
        c += 1;
    }
    let r = n;
    println!("\nCociente: {}", c);
    println!("Residuo: {}", r);
}
