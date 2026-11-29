package clases;

public class Bosque {
    private Parcela[][] mapa;
    private int filas;
    private int columnas;

    // Desplazamientos para norte, sur, este y oeste
    private static final int[] DF = {-1, 1, 0, 0};
    private static final int[] DC = {0, 0, 1, -1};

    public Bosque(int filas, int columnas) {
        this.filas = filas;
        this.columnas = columnas;
        this.mapa = new Parcela[filas][columnas];
        generarEcosistema();
    }

    public void generarEcosistema() {
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                mapa[i][j] = new Parcela();
            }
        }
    }

    private boolean dentro(int f, int c) {
        return f >= 0 && f < filas && c >= 0 && c < columnas;
    }

    public boolean iniciarIncendio(int fila, int col) {
        if (!dentro(fila, col)) {
            return false;
        }
        if (!mapa[fila][col].esCombustible()) {
            return false;
        }
        mapa[fila][col].prender();
        return true;
    }

    public String getTerreno(int fila, int col) {
        return mapa[fila][col].getNombreTerreno();
    }

    public void avanzarCiclo() {
        // Fase 1: propagación (solo marca, no cambia el estado real)
        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < columnas; c++) {
                if (mapa[f][c].estaArdiendo()) {
                    for (int d = 0; d < 4; d++) {
                        int nf = f + DF[d];
                        int nc = c + DC[d];
                        if (dentro(nf, nc) && mapa[nf][nc].estaIntacta() && mapa[nf][nc].esCombustible()) {
                            mapa[nf][nc].marcarParaArder();
                        }
                    }
                }
            }
        }

        // Fase 2: desgaste (consumirTurno solo actúa en las que están ardiendo)
        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < columnas; c++) {
                mapa[f][c].consumirTurno();
            }
        }

        // Fase 3: actualización
        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < columnas; c++) {
                mapa[f][c].aplicarSiguienteEstado();
            }
        }
    }

    public int contarFocosActivos() {
        int focos = 0;
        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < columnas; c++) {
                if (mapa[f][c].estaArdiendo()) {
                    focos++;
                }
            }
        }
        return focos;
    }

    public boolean crearCortafuegos(int fila, int columna) {
        if (!dentro(fila, columna)) {
            return false;
        }
        if (!mapa[fila][columna].estaIntacta()) {
            return false;
        }
        mapa[fila][columna].convertirEnCortafuegos();
        return true;
    }

    public void mostrarMapa() {
        System.out.print("    ");
        for (int c = 0; c < columnas; c++) {
            System.out.print(c + " ");
        }
        System.out.println();

        System.out.print("  +");
        for (int c = 0; c < columnas; c++) {
            System.out.print("--");
        }
        System.out.println();

        for (int f = 0; f < filas; f++) {
            System.out.print(f + " | ");
            for (int c = 0; c < columnas; c++) {
                System.out.print(mapa[f][c] + " ");
            }
            System.out.println();
        }
    }

    public void mostrarInformeFinal(int ciclos) {
        int calcinadas = 0;
        int salvadas = 0;
        int barreras = 0;

        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < columnas; c++) {
                Parcela p = mapa[f][c];
                if (p.estaCalcinada()) {
                    calcinadas++;
                } else if (p.estaIntacta() && p.esCombustible()) {
                    salvadas++;
                } else if (p.esBarrera()) {
                    barreras++;
                }
            }
        }

        double porcentaje = calcinadas * 100.0 / (filas * columnas);

        System.out.println("=== INFORME FINAL DEL ECOSISTEMA ===");
        System.out.println("- Duración total del incendio: " + ciclos + " ciclos");
        System.out.printf("- Superficie calcinada: %d parcelas (%.1f%%)%n", calcinadas, porcentaje);
        System.out.println("- Bosque intacto: " + salvadas + " parcelas combustibles salvadas");
        System.out.println("- Barreras naturales y artificiales (Agua/Cortafuegos/Roca): " + barreras + " parcelas");
    }
}