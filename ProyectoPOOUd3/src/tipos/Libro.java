package tipos;

public class Libro { // creamos la clase libro
	private final Integer codLibro; //indicamos los atributos que va a tener
	private String titulo;
	private String genero;
	private String autor;
	private String editorial;
	private Integer nPaginas;
	private Boolean tapaDura;
	private Integer unidadesVendidas;
	private Double precio;

	public Libro(Integer codLibro, String titulo, String genero, String autor, String editorial, Integer nPaginas,
			Boolean tapaDura, Double precio) { //iniciamos el constructor 
		this.codLibro = codLibro;
		this.titulo = titulo;
		this.genero = genero;
		this.autor = autor;
		this.editorial = editorial;
		this.nPaginas = nPaginas;
		this.tapaDura = tapaDura;
		this.unidadesVendidas = 0;
		this.precio = precio;
	}
		//Lista de getters y setters (inicio)
	public Integer getcodLibro() {
		return codLibro;
	}

	public Boolean getTapaDura() {
		return tapaDura;
	}

	public void setTapaDura(Boolean tapaDura) {
		this.tapaDura = tapaDura;
	}

	public Integer getUnidadesVendidas() {
		return unidadesVendidas;
	}

	public void setUnidadesVendidas(Integer unidadesVendidas) {
		this.unidadesVendidas = unidadesVendidas;
	}

	public String getTitulo() {
		return titulo;
	}

	public String getGenero() {
		return genero;
	}

	public String getAutor() {
		return autor;
	}

	public String getEditorial() {
		return editorial;
	}

	public Integer getnPaginas() {
		return nPaginas;
	}

	public Double getprecio() {
		return precio;
	}

	public void setprecio(Double precio) {
		this.precio = precio;
	}
	//Lista de getters y setters (final)

	public String toString() { //funcion resumen de cada libro
		return "libro [ " + titulo + ", " + nPaginas + ", " + genero + "]";
	}

	public Double LibroMitadPrecio(Double precio) { // libro rebajado 50%
		Double precioRebaja = precio * 0.5;
		return precioRebaja;
	}

	public Double precioConIva(Double precio) { // libro con IVA
		Double precioIva = precio * 1.21;
		return precioIva;
	}
	public void CantidadDeLibrosVendidos(Integer cantidad) { //La cantidad de libros que se han vendido
		unidadesVendidas += cantidad;
	}
}
