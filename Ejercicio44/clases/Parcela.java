package clases;

public class Parcela {
    private String tipoTerreno;   // T, m, a, ~, ^
    private String estado;        // " " intacta, "*" ardiendo, "#" calcinada
    private int combustible;
    private boolean proximamenteArdiendo = false;

    public Parcela() {
        int aleatorio = (int) (Math.random() * 100) + 1;
        if (aleatorio <= 55) {
            this.tipoTerreno = "T";
            this.combustible = 3;
        } else if (aleatorio <= 75) {
            this.tipoTerreno = "m";
            this.combustible = 1;
        } else if (aleatorio <= 85) {
            this.tipoTerreno = "a";
            this.combustible = 0;
        } else if (aleatorio <= 95) {
            this.tipoTerreno = "~";
            this.combustible = 0;
        } else {
            this.tipoTerreno = "^";
            this.combustible = 0;
        }
        this.estado = " ";
    }

    public boolean esCombustible() {
        return (tipoTerreno.equals("T") || tipoTerreno.equals("m")) && combustible > 0;
    }

    public boolean estaIntacta() {
        return estado.equals(" ");
    }

    public boolean estaArdiendo() {
        return estado.equals("*");
    }

    public boolean estaCalcinada() {
        return estado.equals("#");
    }

    public void prender() {
        if (estaIntacta() && esCombustible()) {
            estado = "*";
        }
    }

    public void marcarParaArder() {
        proximamenteArdiendo = true;
    }

    public void aplicarSiguienteEstado() {
        if (proximamenteArdiendo) {
            estado = "*";
            proximamenteArdiendo = false;
        }
    }

    public void consumirTurno() {
        if (estaArdiendo()) {
            combustible = combustible - 1;
            if (combustible == 0) {
                estado = "#";
            }
        }
    }

    public void convertirEnCortafuegos() {
        tipoTerreno = "~";
        combustible = 0;
    }

    public boolean esBarrera() {
        return tipoTerreno.equals("a") || tipoTerreno.equals("~") || tipoTerreno.equals("^");
    }

    public String getNombreTerreno() {
        if (tipoTerreno.equals("T")) return "Árbol";
        if (tipoTerreno.equals("m")) return "Matorral";
        if (tipoTerreno.equals("a")) return "Agua";
        if (tipoTerreno.equals("~")) return "Cortafuegos";
        return "Roca";
    }

    @Override
    public String toString() {
        if (estado.equals("*")) {
            return "*";
        } else if (estado.equals("#")) {
            return "#";
        } else {
            return tipoTerreno;
        }
    }
}