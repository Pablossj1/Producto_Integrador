//! Problema 74: Dados 5 números, obtener la cantidad de números primos ingresados.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let mut n = [0i32; 5];
    for i in 0..5 {
        n[i] = read_line(&format!("Numero {}: ", i + 1)).parse().unwrap_or(0);
    }
    let mut c = 0;
    for i in 0..5 {
        let val = n[i];
        if val > 1 {
            let mut flag = true;
            for j in 2..=(val / 2) {
                if val % j == 0 {
                    flag = false;
                    break;
                }
            }
            if flag {
                c += 1;
            }
        }
    }
    println!();
    println!("Cantidad: {}", c);
}
