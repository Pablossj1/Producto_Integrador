//! Propuesto 61: Mensaje de bienvenida personalizado

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let nombre = read_line("Ingrese su nombre: ");
    let mensaje = format!("Bienvenido: Sr(a) {}, a su tienda de preferencia", nombre);
    println!("{}", mensaje);
}
