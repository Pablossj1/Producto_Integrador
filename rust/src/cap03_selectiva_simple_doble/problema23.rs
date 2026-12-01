//! Problema 23: Elabore un algoritmo que resuelva una ecuación de primer grado: ax + b = 0.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let a: f32 = read_line("a: ").parse().unwrap_or(0.0);
    let b: f32 = read_line("b: ").parse().unwrap_or(0.0);
    let x = if a != 0.0 { -b / a } else { 0.0 };
    println!("\nx: {}", x);
}
