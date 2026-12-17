package test;
import tipos.Libreria;
import tipos.Libro;
public class TestProyecto {

	public static void main(String[] args) {
		Libreria A1 = new Libreria ("alexandria");
		Libro l1 = new Libro(1, "El nombre del viento", "Fantasía", "Patrick Rothfuss", "Plaza & Janés", 880, true, 24.90);
		Libro l2 = new Libro(2, "1984", "Ciencia ficción", "George Orwell", "Debolsillo", 352, false, 12.95);
		Libro l3 = new Libro(3, "Harry Potter y la piedra filosofal", "Fantasía", "J.K. Rowling", "Salamandra", 256, true, 19.90);
		Libro l4 = new Libro(4, "Dune", "Ciencia ficción", "Frank Herbert", "Debolsillo", 688, true, 22.90);
		Libro l5 = new Libro(5, "El Hobbit", "Fantasía", "J.R.R. Tolkien", "Minotauro", 310, false, 15.50);
		Libro l6 = new Libro(6, "La sombra del viento", "Misterio", "Carlos Ruiz Zafón", "Planeta", 576, true, 21.95);
		Libro l7 = new Libro(6, "La sombra del viento", "Misterio", "Carlos Ruiz Zafón", "Planeta", 576, true, 21.95);

		l2.CantidadDeLibrosVendidos(251);
		l1.CantidadDeLibrosVendidos(75);
		l3.CantidadDeLibrosVendidos(500);
		l4.CantidadDeLibrosVendidos(100);
		l5.CantidadDeLibrosVendidos(101);
		l6.CantidadDeLibrosVendidos(26);
		A1.agregarLibro(l1);
		A1.agregarLibro(l2);
		A1.agregarLibro(l3);
		A1.agregarLibro(l4);
		A1.agregarLibro(l5);
		A1.agregarLibro(l6);
		A1.agregarLibro(l7);
		
		System.out.println("########## Comprobamos que funciona el this.string  ##########");
		System.out.println(l1);
		System.out.println();

		System.out.println("########## Comprobamos la funcion de obtener el precio con IVA  ##########");
		System.out.println(l2.precioConIva(l2.getprecio()));
		System.out.println();

		System.out.println("########## Comprobamos la funcion de obtener el libro a mitad de precio  ##########");
		System.out.println(l3.LibroMitadPrecio(l3.getprecio()));
		System.out.println();

		System.out.println("########## Comprobamos la funcion de obtener los libros de tapa dura  ##########");
		System.out.println(A1.getLibrosDeTapaDura());
		System.out.println();

		System.out.println("########## Comprobamos la funcion de obtener el libro mas vendido y sus unidades (2 funciones)  ##########");
		System.out.print("El libro más vendido es "+A1.getLibroMasVendido());
		System.out.println(" con " +A1.getUnidadesDelLibroMasVendido()+" unidades");
		System.out.println();

		System.out.println("########## Comprobamos la funcion de obtener la media de libros vendidos en total  ##########");
		System.out.println(A1.getMediaDeLibrosVendidos());
		System.out.println();

		System.out.println("########## Comprobamo la funcion de obtener los ingresos brutos totales de la libreria  ##########");
		System.out.println(A1.GetIngresosTotalesDeLaLibreria());
		System.out.println();

		System.out.println("########## Comnprobamos que no existe el libro 18  ##########");
		System.out.println(A1.clasificarLibroPorCodigo(18));
		System.out.println();

		System.out.println("########## Comnprobamos la funcion de obtener el libro mas vendido (en este caso el primero en llegar a 400 ventas  ##########");
		System.out.println(A1.primerLibroMasVendido(400));
		System.out.println();

		System.out.println("########## Comrpobamos la funcion de suma de paginas de forma recursiva con 3 libros (0,1 y 2) ##########");
		System.out.println(A1.sumarPaginas(2));
		System.out.println();

		System.out.println("########## Comprobamos si el catalogo es casi creciente en precios  ##########");
		System.out.println(A1.CatalogoCasiCreciente());
		System.out.println();

		System.out.println("########## Intentamos agregar un libro con codigo repetido  ##########");
		System.out.println(	A1.agregarLibro(l7));
		System.out.println();

		System.out.println("########## Comprobamos que pasa al eliminar un libro y luego volver a eliminarlo  ##########");
		System.out.println(A1.getNumeroLibros());
		A1.eliminarLibro(6);
		System.out.println(A1.getNumeroLibros());
		A1.eliminarLibro(6);
		System.out.println(A1.getNumeroLibros());



	}

}
