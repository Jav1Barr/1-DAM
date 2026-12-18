package tipos;

import java.util.Objects;

public class Producto {
	private final String codigo;
	private String nombre;
	private Double precio;
	private Integer stock;

	public Producto(String codigo, String nombre, Double precio, Integer stock) {
		this.codigo = codigo;
		this.nombre = nombre;
		this.precio = precio;
		this.stock = stock;
	}

	public Producto(String codigo, String nombre, Double precio) {
		this.codigo = codigo;
		this.nombre = nombre;
		this.precio = precio;
		this.stock = 0;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Double getPrecio() {
		return precio;
	}

	public void setPrecio(Double precio) {
		this.precio = precio;
	}

	public String getCodigo() {
		return codigo;
	}

	public Integer getStock() {
		return stock;
	}
	public void vender(Integer unidades) {
		if (getStock() >= unidades) {
			stock -= unidades;
		}
	}
	public void reponer(Integer unidades) {
		if (unidades > 0 ) {
			stock += unidades;
		}
	}
	public Double getValorStock() {
		Double valorTotal = getStock() * getPrecio();
		return valorTotal;
	}

	@Override
	public String toString() {
		return "Producto [codigo=" + codigo + ", nombre=" + nombre + ", precio=" + precio + ", stock=" + stock + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(codigo);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Producto other = (Producto) obj;
		return Objects.equals(codigo, other.codigo);
	}
	
}
