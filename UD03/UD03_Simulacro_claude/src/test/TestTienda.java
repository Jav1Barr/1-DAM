package test;

import tipos.Producto;
import tipos.Tienda;

public class TestTienda {

	public static void main(String[] args) {
		Producto p1 = new Producto("P01", "pizza", 2.89);
		Producto p2 = new Producto("P02", "Pollo entero", 7.58);
		Producto p3 = new Producto("P03", "Helado", 3.65);
		Producto p4 = new Producto("P04", "Mandarina", 0.70);

		Tienda t1 = new Tienda ("Mercadona");
		System.out.println("**** Probamos a reponer stock ****");
		p1.reponer(10);
		p2.reponer(14);
		p3.reponer(5);
		p4.reponer(27);
		System.out.println(p1.getStock());
		System.out.println("");
		System.out.println("**** Probamos a vender 5 unidades del stock ****");
		p1.vender(5);
		p1.vender(8);
		p3.vender(5);
		System.out.println(p3.getStock());
		System.out.println("");
		System.out.println("**** Probamos a calcular el valor total del stock");
		System.out.println(p1.getValorStock());
		System.out.println("");

		System.out.println("**** Comprobamos que se agregan los productos");
		System.out.println(t1.agregarProducto(p1));
		System.out.println(t1.agregarProducto(p2));
		System.out.println(t1.agregarProducto(p3));
		System.out.println(t1.agregarProducto(p4));
		System.out.println(t1.agregarProducto(p2));System.out.println("");
		System.out.println("**** Probamos a contar la cantidad de prodcuto que tenemos ****");
		System.out.println(t1.contarProductos());System.out.println("");
		System.out.println("**** Comprobamos los Stocks a 0 ****");
		System.out.println(t1.obtenerAgotados());System.out.println("");
		System.out.println("**** Comprobamos el valor total del stock de la tienda ****");
		System.out.println(t1.valorInventario());System.out.println();
		System.out.println("**** Comprobanos cual es la racha creciente de stock ****");
		System.out.println(t1.mayorRachaNoDecreciente());System.out.println("");
	}

}
