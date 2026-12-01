//! Problema 25: Dada la hora, minuto y segundo, encuentre la hora del siguiente segundo.

use std::io::{self, Write};

fn read_line(prompt: &str) -> String {
    print!("{}", prompt);
    io::stdout().flush().unwrap();
    let mut input = String::new();
    io::stdin().read_line(&mut input).unwrap();
    input.trim().to_string()
}

pub fn main() {
    let mut h: i32 = read_line("Hora: ").parse().unwrap_or(0);
    let mut m: i32 = read_line("Minuto: ").parse().unwrap_or(0);
    let mut s: i32 = read_line("Segundo: ").parse().unwrap_or(0);

    s += 1;
    if s == 60 {
        s = 0;
        m += 1;
        if m == 60 {
            m = 0;
            h += 1;
            if h == 24 {
                h = 0;
            }
        }
    }
    println!("\nHora: {}", h);
    println!("Minuto: {}", m);
    println!("Segundo: {}", s);
}
