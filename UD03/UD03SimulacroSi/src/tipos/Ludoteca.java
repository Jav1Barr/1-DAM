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
			if (videojuego.getCompletado() != true) {
				res.add(videojuego);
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

	public Integer contarParejas(Integer objetivo) {
		Integer cuentaDeParejas = 0;
		for (int i = 0; i < videojuegos.size(); i++) {
			for (int j = i + 1; j < videojuegos.size(); j++) {
				Videojuego videojuegoUno = videojuegos.get(i);
				Videojuego videojuegoDos = videojuegos.get(j);
				if (objetivo.equals(videojuegoDos.getMinutosJugados() + videojuegoUno.getMinutosJugados())) {
					cuentaDeParejas++;
				}
			}
		}

		return cuentaDeParejas;
	}
	// Al comparar i con j y j ser i+1 evitamos comparar el mismo juego y por eso
	// mismo cuando aumenta i++ y j++
	// los dos suman 1 haciendo que i mire al juego siguiemte y j mire uno por
	// delante

	public Integer mayorRachaCreciente() {

		int longitudMayor = 0;
		int longitudActual = 0;

		if (videojuegos.size() > 0) {

			longitudMayor = 1;
			longitudActual = 1;

			for (int i = 1; i < videojuegos.size(); i++) {

				if (videojuegos.get(i).getMinutosJugados() > videojuegos.get(i - 1).getMinutosJugados()) {

					longitudActual++;

				} else {
					// Se rompe la racha creciente.
					// El videojuego actual es el primer elemento
					// de una nueva racha, por eso empezamos en 1 y no en 0.
					longitudActual = 1;
				}

				// Actualizamos la mayor racha si hemos superado la anterior.
				if (longitudActual > longitudMayor) {
					longitudMayor = longitudActual;
				}
			}
		}

		return longitudMayor;

	}
	public Integer contarCompletadosRecursivo() {

	    return contarCompletadosRecursivo(0);
	}

	private Integer contarCompletadosRecursivo(int i) {

	    int contador = 0;

	    // Caso base: hemos llegado al final de la lista.
	    if (i == videojuegos.size()) {
	        contador = 0;
	    } else {

	        // Caso recursivo: contamos el videojuego actual
	        // si está completado y continuamos con el siguiente.
	        if (videojuegos.get(i).getCompletado()) {
	            contador = 1 + contarCompletadosRecursivo(i + 1);
	        } else {//en este caso no sumamos pero aun asi hay q pasar al siguiente.
	            contador = contarCompletadosRecursivo(i + 1);
	        }
	    }

	    return contador;
	}
	public Videojuego firstLocalMaximum() {
		Videojuego res = null;
		for (int i = 1; i < videojuegos.size(); i++) {
			if(videojuegos.get(i).getMinutosJugados() > videojuegos.get(i - 1).getMinutosJugados() && videojuegos.get(i).getMinutosJugados() > videojuegos.get(i + 1).getMinutosJugados());
			res = videojuegos.get(i);
			break;
		}
		
		return res;
	}

	

	
	
}
