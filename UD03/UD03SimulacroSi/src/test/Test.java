package test;
import tipos.Videojuego;
import tipos.Ludoteca;
public class Test {

	public static void main(String[] args) {

		Videojuego v1= new Videojuego("V01", "titulo1", 90, false);
		Videojuego v2= new Videojuego("V02", "titulo2", 120, true);
		Videojuego v3= new Videojuego("V03", "titulo3", 30, false);
		
		Ludoteca lu = new Ludoteca("mi ludoteca");
		lu.agregarVideojuego(v1);
		lu.agregarVideojuego(v2);
		lu.agregarVideojuego(v3);
		
		//Videojuego V4 = new Videojuego("V01", "titulo3", 150, false);
		//lu.agregarVideojuego(V4);
		System.out.println("--getVideojuegos--");
		System.out.println(lu.getVideojuegos());
		System.out.println("--buscarVideojuego v02 y v456--");
		System.out.println(lu.buscarVideojuego("V02"));
		System.out.println(lu.buscarVideojuego("V456"));
		System.out.println("--obtenerPendientes--");
		System.out.println(lu.obtenerPendientes());
		System.out.println("--masJugado--");
		System.out.println(lu.masJugado());
		System.out.println("--contarVideojuegos--");
		System.out.println(lu.contarVideojuegos());
		System.out.println("--V1jugar 30 y gethorasjugadas v1--");
		v1.jugar(30);
		System.out.println(v1.getHorasJugadas());
		
		System.out.println(lu.firstLocalMaximum());
	}

}
