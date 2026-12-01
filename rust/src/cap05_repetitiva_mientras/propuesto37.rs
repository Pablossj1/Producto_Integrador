//! Propuesto 37: Dado un rango de números (a y b), determine cuántos números primos contiene.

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
        if num >= 2 {
            let mut es_primo = true;
            let mut d = 2;
            while d * d <= num && es_primo {
                if num % d == 0 {
                    es_primo = false;
                }
                d += 1;
            }
            if es_primo {
                cantidad += 1;
            }
        }
        num += 1;
    }

    println!("\nCantidad de numeros primos en [{}, {}]: {}", a, b, cantidad);
}
