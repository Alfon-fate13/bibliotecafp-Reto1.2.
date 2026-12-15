import biblioteca.Biblioteca;

public class LimiteTest {
    static void ok(boolean c, String n) {
        if (!c) throw new AssertionError(n);
        System.out.println("PASS: " + n);
    }

    public static void main(String[] args) {
        Biblioteca b = new Biblioteca();
        for (int i = 1; i <= 4; i++) b.agregar("L" + i, "Autor");
        for (int i = 1; i <= 3; i++) b.prestar(i, "Ana");
        ok(!b.prestar(4, "Ana"), "Rechazar cuarto préstamo");
        b.devolver(1);
        ok(b.prestar(4, "Ana"), "Prestar tras devolver");
    }
}
