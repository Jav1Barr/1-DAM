# Proyecto Librería (POO)

Proyecto de Programación Orientada a Objetos en Java que modela una librería y su catálogo de libros. Permite añadir, buscar y eliminar libros, registrar ventas y calcular estadísticas sobre el catálogo (libro más vendido, ingresos totales, media de ventas, etc.).

## Estructura del proyecto

```
src/
├── tipos/
│   ├── Libro.java       # Clase que representa un libro
│   └── Libreria.java    # Clase que gestiona el catálogo de libros
└── test/
    └── TestProyecto.java  # Programa de prueba con ejemplos de uso
```

## Clases

### `Libro`

Representa un libro individual.

| Atributo | Tipo | Descripción |
|---|---|---|
| `codLibro` | `Integer` | Código único del libro (no se puede modificar) |
| `titulo` | `String` | Título |
| `genero` | `String` | Género literario |
| `autor` | `String` | Autor |
| `editorial` | `String` | Editorial |
| `nPaginas` | `Integer` | Número de páginas |
| `tapaDura` | `Boolean` | `true` si es de tapa dura |
| `unidadesVendidas` | `Integer` | Unidades vendidas (empieza en 0) |
| `precio` | `Double` | Precio en euros |

**Métodos destacados:**

- `toString()`: devuelve un resumen del libro (título, páginas y género).
- `precioConIva(precio)`: devuelve el precio con un 21 % de IVA.
- `LibroMitadPrecio(precio)`: devuelve el precio con un 50 % de descuento.
- `CantidadDeLibrosVendidos(cantidad)`: suma unidades al total de ventas.

### `Libreria`

Gestiona una lista de libros y ofrece operaciones sobre ella.

**Gestión del catálogo**

- `agregarLibro(libro)`: añade un libro si no es `null` y no existe ya otro con el mismo código.
- `buscarLibro(codLibro)`: busca un libro por su código (devuelve `null` si no existe).
- `eliminarLibro(codLibro)`: elimina un libro por su código.
- `getNumeroLibros()`: número total de libros en el catálogo.

**Consultas y filtros**

- `getLibrosConMasPaginas(limite)`: libros con más páginas que el límite indicado.
- `getLibrosDeTapaDura()`: lista de los libros de tapa dura.
- `getLibroMasVendido()` y `getUnidadesDelLibroMasVendido()`: libro más vendido y sus unidades.
- `primerLibroMasVendido(minimoVentas)`: primer libro que alcanza el mínimo de ventas indicado.

**Estadísticas**

- `getMediaDeLibrosVendidos()`: media de unidades vendidas por libro (redondeada a 2 decimales).
- `GetIngresosTotalesDeLaLibreria()`: ingresos brutos totales (precio × unidades vendidas).

**Otras operaciones**

- `clasificarLibro(nPaginas)`: clasifica según el número de páginas:
  - **Corto**: menos de 250
  - **Normal**: de 250 a 499
  - **Largo**: 500 o más
  - **Inválido**: `null` o menor o igual que 0
- `clasificarLibroPorCodigo(codLibro)`: igual que la anterior, buscando el libro por su código (devuelve "No existe" si no está).
- `sumarPaginas(posicion)`: suma **de forma recursiva** las páginas de los libros desde el primero hasta la posición indicada.
- `CatalogoCasiCreciente()`: comprueba si los precios del catálogo van en orden creciente.

## Cómo ejecutarlo

1. Clona o descarga el proyecto.
2. Ábrelo en tu IDE (por ejemplo Eclipse o IntelliJ) como proyecto Java.
3. Ejecuta la clase `test.TestProyecto`.

O desde la terminal, estando en la carpeta `src`:

```bash
javac tipos/*.java test/*.java
java test.TestProyecto
```

## Ejemplo de uso

```java
Libreria libreria = new Libreria("alexandria");
Libro libro = new Libro(1, "El nombre del viento", "Fantasía",
        "Patrick Rothfuss", "Plaza & Janés", 880, true, 24.90);

libro.CantidadDeLibrosVendidos(75);
libreria.agregarLibro(libro);

System.out.println(libreria.getLibroMasVendido());
System.out.println(libreria.GetIngresosTotalesDeLaLibreria());
```

## Pruebas

`TestProyecto` crea una librería con varios libros y comprueba cada método mostrando el resultado por consola. Incluye casos límite, como intentar añadir un libro con un código repetido, buscar un libro que no existe o eliminar un libro dos veces.

## Tecnologías

- Java

## Autor

Javier Barragán — Proyecto de POO, 1.º DAM
