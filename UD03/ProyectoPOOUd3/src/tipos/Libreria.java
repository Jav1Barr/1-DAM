package tipos;

import java.util.ArrayList;
import java.util.List;
import java.math.*;

public class Libreria { // creamos la clase librerian y decimos los atributos que va a tener
	private final String nombre;
	private List<Libro> libros;

	public Libreria(String nombre) { //Creacion del constructor (inicio)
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
	}  //Creacion del constructor (final)

	public Boolean agregarLibro(Libro libro) { // Comprobamos que no existe el libro antes de añadirlo
		Boolean agregado = false;
		if (libro != null && !libros.contains(libro) && buscarLibro(libro.getcodLibro()) == null) {
			agregado = libros.add(libro);
		}
		return agregado;
	}

	public Libro buscarLibro(Integer codLibro) { // Buscamos un libro por su codigo unico 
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

	public Boolean eliminarLibro(Integer codLibro) { // Eliminamos un libro mediante su codigo unico
		Libro libro = buscarLibro(codLibro);
		Boolean eliminado = false;
		if (libro != null) {
			eliminado = libros.remove(libro);
		}
		return eliminado;
	}

	public int getNumeroLibros() { // obtenemos el numero total de libros que tenemos
		return libros.size();
	}
	public List<Libro> getLibrosConMasPaginas(int limite) { // Buscamos el libro que tenga mas paginas
        List<Libro> resultado = new ArrayList<>(); //al pasar List libros lo que decimos es lo que devuelve la fucion en este caso una lista 
		for (Libro libro : libros) {
			if (libro.getnPaginas() > limite ) {
				resultado.add(libro);
			}
		}
		return new ArrayList<>(libros); // libros es lista 
	}
	public List<Libro> getLibrosDeTapaDura(){ //Buscamos los libros que sean de tapa dura y los devolvemos en una lista nueva
        List<Libro> resultado = new ArrayList<>(); // Creamos una lista de libros llamada resultado
        for (Libro libro : libros) { //recorremo la lista de tipo Libro, con la variable libro de la lista llamada Libros
        	if (libro.getTapaDura() == true) {
        		resultado.add(libro);
        	}
        }
		
		return new ArrayList<>(resultado);
	}
	public Libro getLibroMasVendido(){ // Funcion complementada con getUnidadesDelLibroMasVendido para mostras el libro mas vendido y la otra funcion las unidades vendidas
		Libro masVendido = null;
		for (Libro libro : libros) {
			if(masVendido == null || libro.getUnidadesVendidas() > masVendido.getUnidadesVendidas()) {
				masVendido = libro;
			}
		}
		return masVendido;
	}
	public int getUnidadesDelLibroMasVendido() { // muestra las unidades vendidas del libro mas vendido, se complementa con getLibroMasvendido
		return getLibroMasVendido().getUnidadesVendidas();
	}
	public Double getMediaDeLibrosVendidos() { //Se devuelve la media de cuantos libros se venden en total 
		Double resultado = 0.0;
		for (Libro libro : libros) {
			resultado += libro.getUnidadesVendidas();
		}
		resultado /= libros.size();
		
		return (double) Math.round(resultado *100)/100;
	}
	public Double GetIngresosTotalesDeLaLibreria() { //Ingresos brutos de la libreria por la ventas totales
		Double ingresosTotales = 0.0;
		for (Libro libro : libros) {
			ingresosTotales += libro.getprecio() * libro.getUnidadesVendidas();
		}
		return (double) Math.round(ingresosTotales * 100) / 100 ;
	}
	public String clasificarLibro(Integer nPaginas) { //clasificacion para los libros mediante su numero de paginas (auxiliar de clasificarLibroPorCodigo)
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
	public String clasificarLibroPorCodigo(Integer codLibro) { //Obtenemos el codLibro y pasamos el el nPaginas a la funcion auxiliar clasificarLibro
		Libro libro = buscarLibro(codLibro);
		String clasificacion = "";
		if (libro == null) {
			clasificacion = "No existe";
		}else {
			clasificacion = clasificarLibro(libro.getnPaginas());
		}
		return clasificacion;
	}
	public Libro primerLibroMasVendido( Integer minimoVentas) { //Buscamos el primer libro con un numero de ventas mayor al minimo
		Libro resultado = null;
		for (Libro libro : libros) {
			if (libro.getUnidadesVendidas() >= minimoVentas) {
				resultado = libro;
				break;
			}else {
				resultado =null;
			}
		}
		return resultado;
	}
	public Integer sumarPaginas(Integer posicion) { //sumamos de forma recursiva el total de paginas del total de libros desde el 1 hasta el libro en la posicion especificada
		Integer res = 0;
		if (posicion < 0) {
			res = 0;
		}else {
		 res = libros.get(posicion).getnPaginas() + sumarPaginas(posicion - 1);
		}
		return res;
	}
	
	public Boolean CatalogoCasiCreciente() { // comprobamos si el precio del catalogo es casi creciente o no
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
