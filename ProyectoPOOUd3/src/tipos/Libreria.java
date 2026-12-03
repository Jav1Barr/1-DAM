package tipos;

import java.util.ArrayList;
import java.util.List;
import tipos.Libro;

public class Libreria {
	private final String nombre;
	private List<Libro> libros;

	public Libreria(String nombre) {
		this.nombre = nombre;
		this.libros = new ArrayList<>();
	}

	public List<Libro> getLibros() {
		return libros;
	}

	public void setLibros(List<Libro> libros) {
		this.libros = libros;
	}

	public String getNombre() {
		return nombre;
	}
	public Boolean agregarLibro (Libro libro) {
		Boolean agregado = false;
		if (libro != null && !libros.contains(libro)
				&& buscarLibro(libro.getcodLibro())== null) {
			agregado = libros.add(libro);
		}
		return agregado;
	}

	public Libro buscarLibro(Integer getcodLibro) {
		Libro encontrado = null;
		String codigo = codLibro.trim();
		return encontrado;
	}
	
}
