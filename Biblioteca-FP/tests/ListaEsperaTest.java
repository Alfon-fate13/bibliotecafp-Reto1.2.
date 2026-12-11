import biblioteca.Biblioteca;

public class ListaEsperaTest {
    static void ok(boolean c, String n) {
        if (!c) throw new AssertionError(n);
        System.out.println("PASS: " + n);
    }

    public static void main(String[] args) {
        Biblioteca b = new Biblioteca();
        int id = b.agregar("A", "B").id();
        ok(!b.reservar(id, "Eva"), "No reservar disponible");
        b.prestar(id, "Ana");
        b.reservar(id, "Luis");
        b.reservar(id, "Eva");
        b.devolver(id);
        ok("Luis".equals(b.listar().get(0).prestatario()), "Orden de la cola");
    }
}
