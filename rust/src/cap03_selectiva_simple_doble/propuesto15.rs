//! Propuesto 15: Ordenar tres números enteros en forma ascendente y descendente

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let mut a: i64 = read_line("Ingrese el primer número entero: ").parse().unwrap_or(0);
    let mut b: i64 = read_line("Ingrese el segundo número entero: ").parse().unwrap_or(0);
    let mut c: i64 = read_line("Ingrese el tercer número entero: ").parse().unwrap_or(0);
    if a > b { std::mem::swap(&mut a, &mut b); }
    if a > c { std::mem::swap(&mut a, &mut c); }
    if b > c { std::mem::swap(&mut b, &mut c); }
    println!("Ascendente: {}, {}, {}", a, b, c);
    println!("Descendente: {}, {}, {}", c, b, a);
}
