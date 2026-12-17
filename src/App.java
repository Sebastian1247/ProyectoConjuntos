import java.util.Arrays;
import java.util.List;

/**
 * Programa de prueba de la clase {@link Conjunto}.
 * <p>
 * Ejecuta las 13 operaciones del enunciado con sus mismos ejemplos. Los días de
 * la semana se representan con números: lunes = 1, martes = 2, miércoles = 3,
 * jueves = 4, viernes = 5, sábado = 6 y domingo = 7.
 * <p>
 * Cada sección se ejecuta dentro de su propio bloque {@code try/catch}, de modo
 * que si una operación lanza una excepción se informa en consola y el programa
 * continúa con la siguiente sección en lugar de terminar con error.
 *
 * @author Sebastián Verdugo Bermúdez
 * @version 1.0
 */
public class App {

    /**
     * Constructor privado: la clase solo tiene el método main y no se instancia.
     */
    private App() {
    }

    /**
     * Punto de entrada del programa. Crea los conjuntos de ejemplo y muestra en
     * consola el resultado de cada operación.
     *
     * @param args argumentos de la línea de comandos (no se usan)
     */
    public static void main(String[] args) {
        Conjunto vacio = new Conjunto();
        Conjunto conRepetidos = new Conjunto(Arrays.asList(1, 1, 2, null, 3));
        // A = {martes, jueves, sábado}
        Conjunto a = new Conjunto(List.of(2, 4, 6));
        Conjunto b = new Conjunto(List.of(2, 3, 4, 5, 6, 7));
        Conjunto semana = new Conjunto(List.of(1, 2, 3, 4, 5, 6, 7));
        // c = {lunes, miércoles, jueves, viernes, domingo}
        Conjunto c = new Conjunto(List.of(1, 3, 4, 5, 7));

        System.out.println();
        System.out.println("=== Constructores ===");
        try {
            System.out.println("Vacío: " + vacio);
            System.out.println("A partir de [1, 1, 2, null, 3]: " + conRepetidos);
        } catch (RuntimeException e) {
            System.out.println("Error inesperado en la sección: " + e);
        }

        System.out.println();
        System.out.println("=== 1. Conjunto vacío (isEmpty) ===");
        try {
            System.out.println(vacio + " está vacío? " + vacio.isEmpty());
            System.out.println(conRepetidos + " está vacío? " + conRepetidos.isEmpty());
        } catch (RuntimeException e) {
            System.out.println("Error inesperado en la sección: " + e);
        }

        System.out.println();
        System.out.println("=== 2. Pertenencia (contains) ===");
        try {
            System.out.println("A = " + a);
            System.out.println("6 pertenece a A? " + a.contains(6));
            System.out.println("1 pertenece a A? " + a.contains(1));
        } catch (RuntimeException e) {
            System.out.println("Error inesperado en la sección: " + e);
        }

        System.out.println();
        System.out.println("=== 3. Subconjunto (subset) ===");
        try {
            System.out.println("A = " + a + "   B = " + b);
            System.out.println("A es subconjunto de B? " + a.subset(b));
            System.out.println("B es subconjunto de A? " + b.subset(a));
            System.out.println("{} es subconjunto de A? " + vacio.subset(a));
        } catch (RuntimeException e) {
            System.out.println("Error inesperado en la sección: " + e);
        }

        System.out.println();
        System.out.println("=== 4. Subconjunto propio (subsetP) ===");
        try {
            System.out.println("A = " + a + "   B = " + semana);
            System.out.println("A es subconjunto propio de B? " + a.subsetP(semana));
            System.out.println("A es subconjunto propio de A? " + a.subsetP(a));
        } catch (RuntimeException e) {
            System.out.println("Error inesperado en la sección: " + e);
        }

        System.out.println();
        System.out.println("=== 5. Unión (union) ===");
        try {
            System.out.println("A = " + a + "   B = " + c);
            System.out.println("A union B = " + a.union(c));
        } catch (RuntimeException e) {
            System.out.println("Error inesperado en la sección: " + e);
        }

        System.out.println();
        System.out.println("=== 6. Intersección (intersection) ===");
        try {
            System.out.println("A interseccion B = " + a.intersection(c));
        } catch (RuntimeException e) {
            System.out.println("Error inesperado en la sección: " + e);
        }

        System.out.println();
        System.out.println("=== 7. Diferencia (difference) ===");
        try {
            System.out.println("A - B = " + a.difference(c));
            System.out.println("B - A = " + c.difference(a));
        } catch (RuntimeException e) {
            System.out.println("Error inesperado en la sección: " + e);
        }

        System.out.println();
        System.out.println("=== 8. Complemento (complement) ===");
        try {
            System.out.println("U = " + semana + "   A = " + c);
            System.out.println("Complemento de A = " + c.complement(semana));
        } catch (RuntimeException e) {
            System.out.println("Error inesperado en la sección: " + e);
        }

        System.out.println();
        System.out.println("=== 9. Clonación (clone) ===");
        try {
            Conjunto copia = a.clone();
            System.out.println("A = " + a + "   copia = " + copia);
            System.out.println("Son iguales (equals)? " + a.equals(copia));
            System.out.println("Son el mismo objeto (==)? " + (a == copia));
        } catch (RuntimeException e) {
            System.out.println("Error inesperado en la sección: " + e);
        }

        System.out.println();
        System.out.println("=== 10. Listar elementos (toString) ===");
        try {
            System.out.println("A = " + a.toString());
        } catch (RuntimeException e) {
            System.out.println("Error inesperado en la sección: " + e);
        }

        System.out.println();
        System.out.println("=== 11. Igualdad (equals) ===");
        try {
            Conjunto desordenado = new Conjunto(List.of(6, 2, 4));
            System.out.println(a + " = " + desordenado + "? " + a.equals(desordenado));
            System.out.println(a + " = " + c + "? " + a.equals(c));
        } catch (RuntimeException e) {
            System.out.println("Error inesperado en la sección: " + e);
        }

        System.out.println();
        System.out.println("=== 12. Producto cartesiano (productC) ===");
        try {
            Conjunto p = new Conjunto(List.of(1, 4, 14));
            Conjunto q = new Conjunto(List.of(1, 3));
            System.out.println("A = " + p + "   B = " + q);
            System.out.println("A x B = " + Conjunto.formatear(p.productC(q)));
        } catch (RuntimeException e) {
            System.out.println("Error inesperado en la sección: " + e);
        }

        System.out.println();
        System.out.println("=== 13. Conjunto potencia (pow) ===");
        try {
            Conjunto r = new Conjunto(List.of(1, 2, 3));
            System.out.println("A = " + r);
            System.out.println("P(A) = " + Conjunto.formatear(r.pow()));
            System.out.println("|P(A)| = " + r.pow().size());
        } catch (RuntimeException e) {
            System.out.println("Error inesperado en la sección: " + e);
        }

        // Casos inválidos provocados a propósito: cada uno en su propio try/catch
        System.out.println();
        System.out.println("=== 14. Manejo de errores ===");
        try {
            new Conjunto(List.of(8, 9)).complement(semana);
            System.out.println("Complemento de {8, 9} respecto de U -> sin error");
        } catch (IllegalArgumentException e) {
            System.out.println("Complemento de {8, 9} respecto de U -> error controlado: "
                    + "IllegalArgumentException: " + e.getMessage());
        }

        try {
            new Conjunto(null);
            System.out.println("Crear un conjunto a partir de null -> sin error");
        } catch (NullPointerException e) {
            System.out.println("Crear un conjunto a partir de null -> error controlado: "
                    + "NullPointerException");
        }

        try {
            a.union(null);
            System.out.println("A union null -> sin error");
        } catch (IllegalArgumentException e) {
            System.out.println("A union null -> error controlado: "
                    + "IllegalArgumentException: " + e.getMessage());
        }

        try {
            a.subset(null);
            System.out.println("A es subconjunto de null? -> sin error");
        } catch (IllegalArgumentException e) {
            System.out.println("A es subconjunto de null? -> error controlado: "
                    + "IllegalArgumentException: " + e.getMessage());
        }

        System.out.println();
        System.out.println("Fin del programa.");
    }
}
