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
     * Constructor privado: la clase solo tiene métodos estáticos y no se instancia.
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

        seccion("Constructores", () -> {
            System.out.println("Vacío: " + vacio);
            System.out.println("A partir de [1, 1, 2, null, 3]: " + conRepetidos);
        });

        seccion("1. Conjunto vacío (isEmpty)", () -> {
            System.out.println(vacio + " está vacío? " + vacio.isEmpty());
            System.out.println(conRepetidos + " está vacío? " + conRepetidos.isEmpty());
        });

        seccion("2. Pertenencia (contains)", () -> {
            System.out.println("A = " + a);
            System.out.println("6 pertenece a A? " + a.contains(6));
            System.out.println("1 pertenece a A? " + a.contains(1));
        });

        seccion("3. Subconjunto (subset)", () -> {
            System.out.println("A = " + a + "   B = " + b);
            System.out.println("A es subconjunto de B? " + a.subset(b));
            System.out.println("B es subconjunto de A? " + b.subset(a));
            System.out.println("{} es subconjunto de A? " + vacio.subset(a));
        });

        seccion("4. Subconjunto propio (subsetP)", () -> {
            System.out.println("A = " + a + "   B = " + semana);
            System.out.println("A es subconjunto propio de B? " + a.subsetP(semana));
            System.out.println("A es subconjunto propio de A? " + a.subsetP(a));
        });

        seccion("5. Unión (union)", () -> {
            System.out.println("A = " + a + "   B = " + c);
            System.out.println("A union B = " + a.union(c));
        });

        seccion("6. Intersección (intersection)", () -> {
            System.out.println("A interseccion B = " + a.intersection(c));
        });

        seccion("7. Diferencia (difference)", () -> {
            System.out.println("A - B = " + a.difference(c));
            System.out.println("B - A = " + c.difference(a));
        });

        seccion("8. Complemento (complement)", () -> {
            System.out.println("U = " + semana + "   A = " + c);
            System.out.println("Complemento de A = " + c.complement(semana));
        });

        seccion("9. Clonación (clone)", () -> {
            Conjunto copia = a.clone();
            System.out.println("A = " + a + "   copia = " + copia);
            System.out.println("Son iguales (equals)? " + a.equals(copia));
            System.out.println("Son el mismo objeto (==)? " + (a == copia));
        });

        seccion("10. Listar elementos (toString)", () -> {
            System.out.println("A = " + a.toString());
        });

        seccion("11. Igualdad (equals)", () -> {
            Conjunto desordenado = new Conjunto(List.of(6, 2, 4));
            System.out.println(a + " = " + desordenado + "? " + a.equals(desordenado));
            System.out.println(a + " = " + c + "? " + a.equals(c));
        });

        seccion("12. Producto cartesiano (productC)", () -> {
            Conjunto p = new Conjunto(List.of(1, 4, 14));
            Conjunto q = new Conjunto(List.of(1, 3));
            System.out.println("A = " + p + "   B = " + q);
            System.out.println("A x B = " + Conjunto.formatear(p.productC(q)));
        });

        seccion("13. Conjunto potencia (pow)", () -> {
            Conjunto r = new Conjunto(List.of(1, 2, 3));
            System.out.println("A = " + r);
            System.out.println("P(A) = " + Conjunto.formatear(r.pow()));
            System.out.println("|P(A)| = " + r.pow().size());
        });

        seccion("14. Manejo de errores", () -> {
            intentar("Complemento de {8, 9} respecto de U",
                    () -> new Conjunto(List.of(8, 9)).complement(semana));
            intentar("Crear un conjunto a partir de null", () -> new Conjunto(null));
            intentar("A union null", () -> a.union(null));
            intentar("A es subconjunto de null?", () -> a.subset(null));
        });

        System.out.println();
        System.out.println("Fin del programa.");
    }

    /**
     * Imprime el encabezado de una sección y ejecuta su prueba. Si la prueba lanza
     * una excepción, se muestra el error y el programa sigue con la siguiente
     * sección.
     *
     * @param texto  nombre de la sección
     * @param prueba código que se ejecuta en la sección
     */
    private static void seccion(String texto, Runnable prueba) {
        System.out.println();
        System.out.println("=== " + texto + " ===");
        try {
            prueba.run();
        } catch (RuntimeException e) {
            System.out.println("Error inesperado en la sección: " + describir(e));
        }
    }

    /**
     * Ejecuta una operación que puede fallar e informa si lanzó una excepción.
     * Se usa para mostrar que los casos inválidos se controlan sin detener el
     * programa.
     *
     * @param descripcion texto que identifica la operación
     * @param accion      operación que se intenta ejecutar
     */
    private static void intentar(String descripcion, Runnable accion) {
        try {
            accion.run();
            System.out.println(descripcion + " -> sin error");
        } catch (RuntimeException e) {
            System.out.println(descripcion + " -> error controlado: " + describir(e));
        }
    }

    /**
     * Arma un texto corto con el tipo de la excepción y, si lo tiene, su mensaje.
     * El mensaje de {@link NullPointerException} se omite porque lo genera la
     * máquina virtual y no es claro para el usuario.
     *
     * @param e excepción que se describe
     * @return el tipo de la excepción y su mensaje
     */
    private static String describir(RuntimeException e) {
        String detalle = e.getClass().getSimpleName();
        if (!(e instanceof NullPointerException) && e.getMessage() != null) {
            detalle = detalle + ": " + e.getMessage();
        }
        return detalle;
    }
}
