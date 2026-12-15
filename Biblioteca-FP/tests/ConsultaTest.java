import biblioteca.Biblioteca;

public class ConsultaTest {
    static void ok(boolean c, String n) {
        if (!c) throw new AssertionError(n);
        System.out.println("PASS: " + n);
    }

    public static void main(String[] args) {
        Biblioteca b = new Biblioteca();
        b.prestar(b.agregar("A", "B").id(), "Ana");
        ok(b.prestamosDe("ANA").size() == 1, "Ignorar mayúsculas");
        ok(b.prestamosDe("Luis").isEmpty(), "Persona sin libros");
    }
}
