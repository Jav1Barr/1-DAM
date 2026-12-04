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
		return new ArrayList<>(libros);
	}

	public void setLibros(List<Libro> libros) {
		this.libros = libros;
	}

	public String getNombre() {
		return nombre;
	}

	public Boolean agregarLibro(Libro libro) {
		Boolean agregado = false;
		if (libro != null && !libros.contains(libro) && buscarLibro(libro.getcodLibro()) == null) {
			agregado = libros.add(libro);
		}
		return agregado;
	}

	public Libro buscarLibro(Integer codLibro) {
		Libro encontrado = null;
		Integer codigo = codLibro;
		for (Libro libro : libros) { // Libro es el tipo (Clase) libro es la variable ( cada libro) y libros es la lista que se usa.
			if (libro.getcodLibro().equals(codigo)) {
				encontrado = libro;
				break;
			}
		}
		return encontrado;
	}

	public Boolean eliminarLibro(Integer codLibro) {
		Libro libro = buscarLibro(codLibro);
		Boolean eliminado = false;
		if (libro != null) {
			eliminado = libros.remove(libro);
		}
		return eliminado;
	}

	public int getNumeroLibros() {
		return libros.size();
	}
	public List<Libro> getLibrosConMasPaginas(int limite) {
        List<Libro> resultado = new ArrayList<>();
		for (Libro libro : libros) {
			if (libro.getnPaginas() > limite ) {
				resultado.add(libro);
			}
		}
		return new ArrayList<>(libros); // libros es lista 
	}

}
