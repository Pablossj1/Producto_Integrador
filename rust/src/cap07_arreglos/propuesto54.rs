//! Propuesto 54: Ordene 5 números en un vector según la forma que se indique: 'A' (ascendente) o 'D' (descendente).

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let mut v = [0i32; 5];
    for i in 0..5 {
        v[i] = read_line(&format!("Numero {}: ", i + 1)).parse().unwrap_or(0);
    }
    let forma = read_line("Forma de ordenamiento ('A' ascendente / 'D' descendente): ")
        .to_uppercase();
    let asc = forma.starts_with('A');
    let desc = forma.starts_with('D');
    for i in 0..4 {
        for j in 0..(4 - i) {
            if (asc && v[j] > v[j + 1]) || (desc && v[j] < v[j + 1]) {
                v.swap(j, j + 1);
            }
        }
    }
    print!("\nVector ordenado:");
    for val in &v {
        print!(" {}", val);
    }
    println!();
}
