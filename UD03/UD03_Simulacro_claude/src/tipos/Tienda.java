package tipos;

import java.util.List;
import java.util.ArrayList;

public class Tienda {
	private String nombre;
	private List<Producto> productos;

	public Tienda(String nombre) {
		this.nombre = nombre;
		this.productos = new ArrayList<>();
	}

	public String getNombre() {
		return nombre;
	}

	public List<Producto> getProductos() {
		return new ArrayList<>(productos);
	}

	public Producto buscarProducto(String codigo) {
		Producto res = null;
		if (codigo != null) {
			for (Producto p : productos) {
				if (p.getCodigo().equals(codigo)) {
					res = p;
					break;
				}
			}
		}

		return res;
	}

	public Boolean agregarProducto(Producto producto) {
		Boolean agregado = false;
		if (producto != null && buscarProducto(producto.getCodigo()) == null) {
			productos.add(producto);
			agregado = true;
		}

		return agregado;
	}

	public Integer contarProductos() {
		Integer res = productos.size();
		return res;
	}

	public List<Producto> obtenerAgotados() {
		List<Producto> res = new ArrayList<Producto>();
		for (Producto p : productos) {
			if (p.getStock() == 0) {
				res.add(p);
			}
		}
		return res;
	}

	public Double valorInventario() {
		Double res = 0.0;
		for (Producto p : productos) {
			res += p.getValorStock();
		}

		return res;
	}

	public Integer mayorRachaNoDecreciente() { // resuelto por claude (Vaya comecabeza)
	    Integer mayor = 0;
	    for (int i = 0; i < productos.size(); i++) {
	        Integer actual = 1;                       // (1)
	        for (int j = i + 1; j < productos.size(); j++) {
	            if (productos.get(j).getStock() >= productos.get(j - 1).getStock()) {   // (3)
	                actual++;
	            } else {
	                break;
	            }
	        }
	        if (actual > mayor) {                     // (2)
	            mayor = actual;
	        }
	    }
	    return mayor;
	}
	public Integer unidadesTotalesRecursivo() {
		return unidadesTotalesRecursivo(0);
	}
	
	private Integer unidadesTotalesRecursivo(int i) {
	    Integer res = 0;
	    if (i == productos.size()) {        // CASO BASE: ya no quedan productos
	        res = 0;
	    } else {                            // CASO RECURSIVO
	        res = productos.get(i).getStock() + unidadesTotalesRecursivo(i + 1);
	    }
	    return res;
	}
	
	public Producto menorPrecioConStock() {
	    Producto res = null;
	    for (Producto p : productos) {
	        if (p.getStock() > 0 && (res == null || p.getPrecio() < res.getPrecio())) {
	            res = p;
	        }
	    }
	    return res;
	}
	
	public String firstPeakCode() {
	    String result = null;
	    for (int i = 1; i < productos.size() - 1; i++) {
	        int current = productos.get(i).getStock();
	        int previous = productos.get(i - 1).getStock();
	        int next = productos.get(i + 1).getStock();
	        if (current > previous && current > next) {
	            result = productos.get(i).getCodigo();
	            break;
	        }
	    }
	    return result;
	}
}
