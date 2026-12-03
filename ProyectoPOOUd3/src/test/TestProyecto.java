package test;

import tipos.Libro;

public class TestProyecto {

	public static void main(String[] args) {
		Libro l1 = new Libro(1, "El nombre del viento", "Fantasía", "Patrick Rothfuss", "Plaza & Janés", 880, true, 24.90);
		Libro l2 = new Libro(2, "1984", "Ciencia ficción", "George Orwell", "Debolsillo", 352, false, 12.95);
		Libro l3 = new Libro(3, "Harry Potter y la piedra filosofal", "Fantasía", "J.K. Rowling", "Salamandra", 256, true, 19.90);
		
		
		System.out.println(l1);
		System.out.println(Libro.precioConIva(l2.getprecio()));
		System.out.println(Libro.LibroMitadPrecio(l3.getprecio()));
	}

}
