//! Propuesto 38: Dado un rango de números (a y b), determine cuántos números capicúa hay.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let mut a: i32 = read_line("Inicio del rango (a): ").parse().unwrap_or(0);
    let mut b: i32 = read_line("Fin del rango (b): ").parse().unwrap_or(0);
    if a > b {
        std::mem::swap(&mut a, &mut b);
    }

    let mut cantidad = 0;
    let mut num = a;
    while num <= b {
        if num >= 0 {
            let mut temp = num;
            let mut inv = 0;
            while temp > 0 {
                inv = inv * 10 + (temp % 10);
                temp /= 10;
            }
            if inv == num {
                cantidad += 1;
            }
        }
        num += 1;
    }

    println!("\nCantidad de numeros capicua en [{}, {}]: {}", a, b, cantidad);
}
