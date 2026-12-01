//! Problema 92: Según las siguientes especificaciones, genere un código basado en el nombre ingresado. 1.er carácter del código: Primer carácter del nombre. 2.o carácter del código: Tercer carácter del nombre. 3.er carácter del código: Último carácter del nombre. 4.o carácter del código: Cantidad de caracteres del nombre.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let n = read_line("Nombre: ");
    let chars: Vec<char> = n.chars().collect();
    let p = if !chars.is_empty() { chars[0].to_string() } else { String::new() };
    let t = if chars.len() >= 3 { chars[2].to_string() } else { String::new() };
    let u = if !chars.is_empty() { chars[chars.len() - 1].to_string() } else { String::new() };
    let c = format!("{}{}{}{}", p, t, u, chars.len()).to_uppercase();
    println!();
    println!("Codigo: {}", c);
}
