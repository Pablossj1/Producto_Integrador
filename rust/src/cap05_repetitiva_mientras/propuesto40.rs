//! Propuesto 40: Dados 2 números, obtener el MCD (máximo común divisor) usando el método de factorización simultánea.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let a: i32 = read_line("Primer numero: ").parse().unwrap_or(0);
    let b: i32 = read_line("Segundo numero: ").parse().unwrap_or(0);

    let mut x = a.abs();
    let mut y = b.abs();
    let mut mcd;

    if x == 0 {
        mcd = y;
    } else if y == 0 {
        mcd = x;
    } else {
        mcd = 1;
        let mut d = 2;
        while d <= x && d <= y {
            if x % d == 0 && y % d == 0 {
                mcd *= d;
                x /= d;
                y /= d;
            } else {
                d += 1;
            }
        }
    }

    println!("\nMCD (Factorizacion simultanea): {}", mcd);
}
