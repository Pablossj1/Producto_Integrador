//! Propuesto 47: Calcule la suma de la serie: s = 1/0! + x/1! + x^2/2! + ... + x^n/n! (ingresar x y n).

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let x: f64 = read_line("Ingrese x: ").parse().unwrap_or(0.0);
    let n: i32 = read_line("Ingrese n: ").parse().unwrap_or(0);
    let mut s: f64 = 1.0;
    let mut pot: f64 = 1.0;
    let mut fact: f64 = 1.0;
    for i in 1..=n {
        pot *= x;
        fact *= i as f64;
        s += pot / fact;
    }
    println!("\nSuma de la serie (s): {:.6}", s);
}
