//! Problema 76: Lea 4 números y almacénelos en un vector llamado «A», y otros 4 números en un vector llamado «B», y determine cuántos números de «A» se encuentran en «B».

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let mut a = [0i32; 4];
    let mut b = [0i32; 4];
    println!("Arreglo A");
    println!("==========");
    for i in 0..4 {
        a[i] = read_line(&format!("Numero {}: ", i + 1)).parse().unwrap_or(0);
    }
    println!();
    println!("Arreglo B");
    println!("==========");
    for i in 0..4 {
        b[i] = read_line(&format!("Numero {}: ", i + 1)).parse().unwrap_or(0);
    }
    let mut c = 0;
    for i in 0..4 {
        for j in 0..4 {
            if a[i] == b[j] {
                c += 1;
            }
        }
    }
    println!();
    println!("Cantidad: {}", c);
}
