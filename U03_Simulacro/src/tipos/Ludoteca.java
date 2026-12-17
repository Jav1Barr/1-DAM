package tipos;

import java.util.ArrayList;
import java.util.List;

public class Ludoteca {
	private String nombre;
	private List<Videojuego> videojuegos;

	public Ludoteca(String nombre) {
		this.nombre = nombre;
		this.videojuegos = new ArrayList<>();
	}

	public String getNombre() {
		return nombre;
	}

	public List<Videojuego> getVideojuegos() {
		return new ArrayList<>(videojuegos);
	}

	public Videojuego buscarVideojuego(String codigo) {
		Videojuego encontrado = null;
		if (codigo != null) { // Te aseguras de que codigo no sea null
			for (Videojuego videojuego : videojuegos) {
				if (videojuego.getCodigo().equals(codigo)) {
					encontrado = videojuego;
					break;
				}
			}
		}
		return encontrado;
	}

	public Boolean agregarVideojuego(Videojuego videojuego) {
		Boolean res = false;
		if (videojuego != null && buscarVideojuego(videojuego.getCodigo()) == null) {
			videojuegos.add(videojuego);
			res = true;
		}

		return res;
	}

	public Integer contarVideojuegos() {
		return videojuegos.size();
	}

	public List<Videojuego> obtenerPendientes() {
		List<Videojuego> res = new ArrayList<Videojuego>();
		for (Videojuego videojuego : videojuegos) {
			if (videojuego.getCompletado() == true) {
				videojuegos.add(videojuego);
			}
		}
		return res;
	}

	public Videojuego masJugado() {
		Videojuego res = null;
		for (Videojuego videojuego : videojuegos) {
			if (res == null || videojuego.getMinutosJugados() > res.getMinutosJugados()) {
				res = videojuego;
			}
		}

		return res;
	}

}
