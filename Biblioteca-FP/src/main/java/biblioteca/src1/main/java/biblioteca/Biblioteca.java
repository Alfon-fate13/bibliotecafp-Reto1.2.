package biblioteca;

import java.util.*;

/** Lógica de negocio del catálogo y los préstamos. */
public class Biblioteca {
    private final Map<Integer, Libro> libros = new LinkedHashMap<>();
    private int siguienteId = 1;
    private final Map<Integer, Queue<String>> reservas = new HashMap<>();

    public Libro agregar(String titulo, String autor) {
        Libro libro = new Libro(siguienteId, validar(titulo), validar(autor), null);
        libros.put(siguienteId++, libro);
        return libro;
    }

    public List<Libro> listar() {
        return new ArrayList<>(libros.values());
    }

    public boolean prestar(int id, String persona) {
        Libro libro = libros.get(id);
        if (libro == null || !libro.disponible()) return false;
        if (prestamosDe(persona).size() >= 3) return false;
        libros.put(id, new Libro(id, libro.titulo(), libro.autor(), validar(persona)));
        return true;
    }

    public boolean reservar(int id, String persona) {
        Libro libro = libros.get(id);
        if (libro == null || libro.disponible()) return false;
        reservas.computeIfAbsent(id, k -> new ArrayDeque<>()).add(validar(persona));
        return true;
    }

    public List<Libro> prestamosDe(String persona) {
        String nombre = validar(persona);
        return libros.values().stream()
                .filter(l -> nombre.equalsIgnoreCase(l.prestatario())).toList();
    }

    public boolean devolver(int id) {
        Libro libro = libros.get(id);
        if (libro == null || libro.disponible()) return false;
        libros.put(id, new Libro(id, libro.titulo(), libro.autor(), null));
        Queue<String> cola = reservas.get(id);
        while (cola != null && !cola.isEmpty()) {
            if (prestar(id, cola.poll())) break;
        }
        return true;
    }

    public boolean eliminar(int id) {
        Libro libro = libros.get(id);
        if (libro == null || !libro.disponible()) return false;
        libros.remove(id);
        return true;
    }

    private static String validar(String texto) {
        if (texto == null || texto.isBlank()) {
            throw new IllegalArgumentException("El texto no puede estar vacío.");
        }
        return texto.strip();
    }
}
