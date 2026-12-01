//! Problema 69: Determine cuántos números primos hay en los primeros N números enteros positivos.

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
    let mut c = 0;
    for i in 2..=n {
        let mut flag = true;
        for j in 2..=(i / 2) {
            if i % j == 0 {
                flag = false;
                break;
            }
        }
        if flag {
            c += 1;
        }
    }
    println!("\nCantidad: {}", c);
}
