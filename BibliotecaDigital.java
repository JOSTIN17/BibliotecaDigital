import java.util.*;

// Clase Libro (inmutable)
final class Libro {
    private final String isbn;
    private final String titulo;
    private final String autor;
    private final String categoria;

    public Libro(String isbn, String titulo, String autor, String categoria) {
        if (isbn == null || isbn.isEmpty() ||
            titulo == null || titulo.isEmpty() ||
            autor == null || autor.isEmpty() ||
            categoria == null || categoria.isEmpty()) {
            throw new IllegalArgumentException("Ningún atributo puede ser nulo o vacío");
        }
        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        this.categoria = categoria;
    }

    public String getIsbn() { return isbn; }
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public String getCategoria() { return categoria; }

    @Override
    public String toString() {
        return titulo + " (" + autor + ") - " + categoria + " [ISBN: " + isbn + "]";
    }
}

// Clase Usuario
class Usuario {
    private String id;
    private String nombre;
    private List<String> isbnsPrestados;

    public Usuario(String id, String nombre) {
        if (id == null || id.isEmpty() || nombre == null || nombre.isEmpty()) {
            throw new IllegalArgumentException("ID y nombre no pueden ser nulos o vacíos");
        }
        this.id = id;
        this.nombre = nombre;
        this.isbnsPrestados = new ArrayList<>();
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public List<String> getIsbnsPrestados() { return isbnsPrestados; }

    public void prestarLibro(String isbn) {
        isbnsPrestados.add(isbn);
    }

    public void devolverLibro(String isbn) {
        isbnsPrestados.remove(isbn);
    }

    @Override
    public String toString() {
        return nombre + " [ID: " + id + "]";
    }
}

// Clase Biblioteca
class Biblioteca {
    private Map<String, Libro> catalogoPorIsbn;
    private Map<String, Usuario> usuariosPorId;
    private Set<String> isbnsPrestados;

    public Biblioteca() {
        catalogoPorIsbn = new HashMap<>();
        usuariosPorId = new HashMap<>();
        isbnsPrestados = new HashSet<>();
    }

    // Funcionalidades
    public void añadirLibro(Libro libro) {
        catalogoPorIsbn.put(libro.getIsbn(), libro);
        System.out.println("Libro añadido: " + libro);
    }

    public void quitarLibro(String isbn) {
        if (catalogoPorIsbn.containsKey(isbn)) {
            catalogoPorIsbn.remove(isbn);
            System.out.println("Libro quitado: " + isbn);
        } else {
            System.out.println("Libro no encontrado: " + isbn);
        }
    }

    public void registrarUsuario(Usuario u) {
        usuariosPorId.put(u.getId(), u);
        System.out.println("Usuario registrado: " + u);
    }

    public void darBajaUsuario(String id) {
        if (usuariosPorId.containsKey(id)) {
            usuariosPorId.remove(id);
            System.out.println("Usuario dado de baja: " + id);
        } else {
            System.out.println("Usuario no encontrado: " + id);
        }
    }

    public void prestarLibro(String idUsuario, String isbn) {
        Usuario usuario = usuariosPorId.get(idUsuario);
        Libro libro = catalogoPorIsbn.get(isbn);

        if (usuario == null) {
            System.out.println("Usuario no encontrado: " + idUsuario);
            return;
        }
        if (libro == null) {
            System.out.println("Libro no encontrado: " + isbn);
            return;
        }
        if (isbnsPrestados.contains(isbn)) {
            System.out.println("Libro ya prestado: " + isbn);
            return;
        }

        usuario.prestarLibro(isbn);
        isbnsPrestados.add(isbn);
        System.out.println("Libro prestado: " + libro + " a " + usuario.getNombre());
    }

    public void devolverLibro(String idUsuario, String isbn) {
        Usuario usuario = usuariosPorId.get(idUsuario);

        if (usuario == null) {
            System.out.println("Usuario no encontrado: " + idUsuario);
            return;
        }
        if (!isbnsPrestados.contains(isbn)) {
            System.out.println("Libro no estaba prestado: " + isbn);
            return;
        }

        usuario.devolverLibro(isbn);
        isbnsPrestados.remove(isbn);
        System.out.println("Libro devuelto: " + isbn + " por " + usuario.getNombre());
    }

    public List<Libro> buscarPorTitulo(String texto) {
        List<Libro> resultado = new ArrayList<>();
        for (Libro libro : catalogoPorIsbn.values()) {
            if (libro.getTitulo().toLowerCase().contains(texto.toLowerCase())) {
                resultado.add(libro);
            }
        }
        return resultado;
    }

    public List<Libro> buscarPorAutor(String texto) {
        List<Libro> resultado = new ArrayList<>();
        for (Libro libro : catalogoPorIsbn.values()) {
            if (libro.getAutor().toLowerCase().contains(texto.toLowerCase())) {
                resultado.add(libro);
            }
        }
        return resultado;
    }

    public List<Libro> buscarPorCategoria(String texto) {
        List<Libro> resultado = new ArrayList<>();
        for (Libro libro : catalogoPorIsbn.values()) {
            if (libro.getCategoria().toLowerCase().contains(texto.toLowerCase())) {
                resultado.add(libro);
            }
        }
        return resultado;
    }

    public List<Libro> listarPrestados(String idUsuario) {
        Usuario usuario = usuariosPorId.get(idUsuario);
        List<Libro> resultado = new ArrayList<>();

        if (usuario != null) {
            for (String isbn : usuario.getIsbnsPrestados()) {
                Libro libro = catalogoPorIsbn.get(isbn);
                if (libro != null) {
                    resultado.add(libro);
                }
            }
        }
        return resultado;
    }
}

// Clase principal Main
public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();

        // Registrar usuarios
        biblioteca.registrarUsuario(new Usuario("U1", "Ana"));
        biblioteca.registrarUsuario(new Usuario("U2", "Luis"));

        // Añadir libros
        biblioteca.añadirLibro(new Libro("ISBN-001", "Clean Code", "Robert C. Martin", "Software"));
        biblioteca.añadirLibro(new Libro("ISBN-002", "Effective Java", "Joshua Bloch", "Java"));

        // Prestar libros
        biblioteca.prestarLibro("U1", "ISBN-001");
        biblioteca.prestarLibro("U2", "ISBN-002");

        // Listar libros prestados
        System.out.println("Libros prestados a Ana:");
        for (Libro l : biblioteca.listarPrestados("U1")) {
            System.out.println(l);
        }

        // Devolver libro
        biblioteca.devolverLibro("U1", "ISBN-001");

        // Buscar por autor
        System.out.println("\nBuscar libros por autor 'Bloch':");
        for (Libro l : biblioteca.buscarPorAutor("Bloch")) {
            System.out.println(l);
        }

        // Buscar por categoría
        System.out.println("\nBuscar libros por categoría 'Software':");
        for (Libro l : biblioteca.buscarPorCategoria("Software")) {
            System.out.println(l);
        }
    }
}
