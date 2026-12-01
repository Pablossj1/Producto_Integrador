//! Problema 102: Ordene 4 números usando el método de ordenación por intercambio (burbuja). Cree un procedimiento para resolver el problema.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn ordenar(n: &mut [i32]) {
    let ls = n.len() - 1;
    for _ in 0..ls {
        for j in 0..ls {
            if n[j] > n[j + 1] {
                let tmp = n[j];
                n[j] = n[j + 1];
                n[j + 1] = tmp;
            }
        }
    }
}

pub fn main() {
    let mut n = [0i32; 4];
    for i in 0..4 {
        n[i] = read_line(&format!("Numero {}: ", i + 1)).parse().unwrap_or(0);
    }
    ordenar(&mut n);
    println!();
    println!("Ordenado");
    for i in 0..4 {
        println!("Numero {}: {}", i + 1, n[i]);
    }
}
