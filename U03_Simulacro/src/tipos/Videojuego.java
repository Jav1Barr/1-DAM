package tipos;

import java.util.Objects;

public class Videojuego {
	private final String codigo;
	private String titulo;
	private Integer minutosJugados;
	private Boolean completado;

	public Videojuego(String codigo, String titulo, Integer minutosJugados, Boolean completado) {
		this.codigo = codigo;
		this.titulo = titulo;
		this.minutosJugados = minutosJugados;
		this.completado = completado;
	}

	public Videojuego(String codigo, String titulo) {
		this.codigo = codigo;
		this.titulo = titulo;
		this.minutosJugados = 0;
		this.completado = false;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public Integer getMinutosJugados() {
		return minutosJugados;
	}

	public Boolean getCompletado() {
		return completado;
	}

	public String getCodigo() {
		return codigo;
	}
	
	public void jugar(Integer minutos) {
		if (minutos > 0 && !this.completado) {
		 this.minutosJugados += minutos;
		}
	}
	public void completar() {
		this.completado = true;
	}
	public Double getHorasJugadas() {
		return this.getHorasJugadas()/60.0;
	}

	@Override
	public String toString() {
		return "Videojuego [codigo=" + codigo + ", titulo=" + titulo + ", minutosJugados=" + minutosJugados
				+ ", completado=" + completado + "]";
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
		Videojuego other = (Videojuego) obj;
		return Objects.equals(codigo, other.codigo);
	}



}
