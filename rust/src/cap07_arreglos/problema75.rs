//! Problema 75: Busque un número en 7 números ingresados; determine la posición y si existe o no el número buscado. Use el método de búsqueda secuencial.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let mut n = [0i32; 7];
    for i in 0..7 {
        n[i] = read_line(&format!("Numero {}: ", i + 1)).parse().unwrap_or(0);
    }
    let nb: i32 = read_line("Numero a buscar: ").parse().unwrap_or(0);
    let mut r = "NO EXISTE";
    let mut p = -1;
    for i in 0..7 {
        if n[i] == nb {
            r = "EXISTE";
            p = i as i32;
            break;
        }
    }
    println!();
    println!("Respuesta: {}", r);
    println!("Posicion: {}", p);
}
