package tipos;

import java.util.ArrayList;
import java.util.List;
import java.math.*;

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
	public List<Libro> getLibrosConMasPaginas(int limite) { //al pasar List libros lo que decimos es lo que devuelve la fucion en este caso una lista 
        List<Libro> resultado = new ArrayList<>();
		for (Libro libro : libros) {
			if (libro.getnPaginas() > limite ) {
				resultado.add(libro);
			}
		}
		return new ArrayList<>(libros); // libros es lista 
	}
	public List<Libro> getLibrosDeTapaDura(){
        List<Libro> resultado = new ArrayList<>(); // Creamos una lista de libros llamada resultado
        for (Libro libro : libros) { //recorremo la lista de tipo Libro, con la variable libro de la lista llamada Libros
        	if (libro.getTapaDura() == true) {
        		resultado.add(libro);
        	}
        }
		
		return new ArrayList<>(resultado);
	}
	public Libro getLibroMasVendido(){
		Libro masVendido = null;
		for (Libro libro : libros) {
			if(masVendido == null || libro.getUnidadesVendidas() > masVendido.getUnidadesVendidas()) {
				masVendido = libro;
			}
		}
		return masVendido;
	}
	public int getUnidadesDelLibroMasVendido() {
		return getLibroMasVendido().getUnidadesVendidas();
	}
	public Double getMediaDeLibrosVendidos() {
		Double resultado = 0.0;
		for (Libro libro : libros) {
			resultado += libro.getUnidadesVendidas();
		}
		resultado /= libros.size();
		
		return (double) Math.round(resultado *100)/100;
	}
	public Double GetIngresosTotalesDeLaLibreria() { //Cuanto ha ingresado de manera bruta la libreria
		Double ingresosTotales = 0.0;
		for (Libro libro : libros) {
			ingresosTotales += libro.getprecio() * libro.getUnidadesVendidas();
		}
		return (double) Math.round(ingresosTotales * 100) / 100 ;
	}
}
