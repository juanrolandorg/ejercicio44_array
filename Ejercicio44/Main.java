import clases.Bosque;
import java.util.Scanner;

public class Main {

    static int leerEntero(Scanner sc, String mensaje, int min, int max) {
        while (true) {
            System.out.print(mensaje + " (" + min + "-" + max + "): ");
            String linea = sc.nextLine().trim();
            try {
                int valor = Integer.parseInt(linea);
                if (valor >= min && valor <= max) {
                    return valor;
                }
                System.out.println("Error: El valor debe estar entre " + min + " y " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Error: Debes introducir un número entero válido.");
            }
        }
    }

    static void mostrarCiclo(Bosque bosque, int ciclo, int focos) {
        System.out.println();
        if (focos == 0) {
            System.out.println("=== CICLO " + ciclo + " (Focos activos: 0 - INCENDIO EXTINGUIDO) ===");
        } else {
            System.out.println("=== CICLO " + ciclo + " (Focos activos: " + focos + ") ===");
        }
        bosque.mostrarMapa();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== SIMULADOR DE INCENDIO FORESTAL ===");
        int n = leerEntero(sc, "Introduce el tamaño del bosque cuadrado", 4, 20);
        Bosque bosque = new Bosque(n, n);

        System.out.println();
        System.out.println("=== INICIO DE LA SIMULACIÓN ===");
        System.out.println("Leyenda: [T] Árbol (3t) | [m] Matorral (1t) | [a] Agua | [~] Cortafuegos | [^] Roca | [*] Fuego | [#] Ceniza");
        System.out.println();
        bosque.mostrarMapa();

        boolean prendido = false;
        while (!prendido) {
            System.out.println();
            int fila = leerEntero(sc, "Introduce fila de impacto del rayo", 0, n - 1);
            int col = leerEntero(sc, "Introduce columna de impacto del rayo", 0, n - 1);
            prendido = bosque.iniciarIncendio(fila, col);
            if (!prendido) {
                System.out.println("Esa parcela no es combustible (" + bosque.getTerreno(fila, col)
                        + "). El rayo no ha prendido.");
            }
        }

        int ciclo = 1;
        int focos = bosque.contarFocosActivos();
        mostrarCiclo(bosque, ciclo, focos);

        while (focos > 0) {
            System.out.println();
            System.out.println("Pulsa ENTER para avanzar ciclo...");
            sc.nextLine();

            bosque.avanzarCiclo();
            ciclo++;
            focos = bosque.contarFocosActivos();
            mostrarCiclo(bosque, ciclo, focos);
        }

        System.out.println();
        bosque.mostrarInformeFinal(ciclo);
    }
}