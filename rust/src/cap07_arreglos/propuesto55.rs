//! Propuesto 55: Ingrese 6 números en un vector y determine cuántos números repetidos existen.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let mut v = [0i32; 6];
    let mut contado = [false; 6];
    for i in 0..6 {
        v[i] = read_line(&format!("Numero {}: ", i + 1)).parse().unwrap_or(0);
    }
    let mut valores_distintos_repetidos = 0;
    let mut total_repeticiones = 0;
    for i in 0..6 {
        if !contado[i] {
            let mut ocurrencias = 1;
            for j in (i + 1)..6 {
                if v[j] == v[i] {
                    ocurrencias += 1;
                    contado[j] = true;
                }
            }
            if ocurrencias > 1 {
                valores_distintos_repetidos += 1;
                total_repeticiones += ocurrencias - 1;
            }
        }
    }
    println!("\nCantidad de valores distintos que se repiten: {}", valores_distintos_repetidos);
    println!("Total de repeticiones excedentes: {}", total_repeticiones);
}
