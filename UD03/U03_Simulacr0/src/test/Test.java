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
	}

}
