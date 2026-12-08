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
	public String clasificarLibro(Integer nPaginas) {
	    String clasificacion;
	    if (nPaginas == null || nPaginas <= 0) {
	        clasificacion = "Inválido";
	    } else if (nPaginas < 250) {
	        clasificacion = "Corto";
	    } else if (nPaginas < 500) {
	        clasificacion = "Normal";
	    } else {
	        clasificacion = "Largo";
	    }
	    return clasificacion;
	}
	public String clasificarLibroPorCodigo(Integer codLibro) {
		Libro libro = buscarLibro(codLibro);
		String clasificacion = "";
		if (libro == null) {
			clasificacion = "No existe";
		}else {
			clasificacion = clasificarLibro(libro.getnPaginas());
		}
		return clasificacion;
	}
	public Libro primerLibroMasVendido( Integer minimoVentas) {
		Libro resultado = null;
		for (Libro libro : libros) {
			if (libro.getUnidadesVendidas() >= minimoVentas) {
				resultado = libro;
			}else {
				resultado =null;
			}
		}
		return resultado;
	}
	public Integer sumarPaginas(Integer posicion) {
		Integer res = 0;
		if (posicion < 0) {
			res = 0;
		}else {
		 res = libros.get(posicion).getnPaginas() + sumarPaginas(posicion - 1);
		}
		return res;
	}
	
	public Boolean CatalogoCasiCreciente() {
		boolean res = true;
		for (int i = 1; i < libros.size() ; i++) {
			if (libros.get(i).getprecio() <  libros.get( i -1).getprecio()) {
				res =false;
				break;
			}
		}
		return res;
	}
}
