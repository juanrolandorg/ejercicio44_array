package clases;

public class Parcela {
    // gestiona su propio ciclo de vida

    // atributos:
    private String tipoTerreno;
    // puede ser arbol (T), matorral(m), agua(a), cortafuegos(~), roca(^)
    private String estado;
    // puede ser intacta (" "), ardiendo("*") o calcinada("#)
    private int combustible; // numero de ciclos que tarda en pegarse fuego
    // para arboles -->3; matorrales -->1; el resto 0 que no arde
    private boolean proximamenteArdiendo = false;

    // creo el constructor
    public Parcela() {
        // genero aleatoriamente el terreno
        // 55% arbol, 20% matorral, 10% agua, 10% cortafuegos. 5%roca
        // inicio su estado como intacta y su combustible como toque

        // tengo que hacer que tipo terreno sea aleatorio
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

    // creo los métodos
    /**
     * 
     * @param combustible
     * @return
     */
    public static boolean esCombustible(int combustible) {
        boolean arde = true;
        if (combustible > 0) {
            arde = true;
        } else {
            arde = false;
        }

        // necesito hacer que si puede arder, devuelva true, si no false
        return arde;
    }

    /**
     * 
     * @param estado
     * @return
     */
    public boolean estaIntacta() {
        boolean intacta = true;
        if (this.estado.equals(" ")) {
            intacta = true;
        } else {
            intacta = false;
        }

        return intacta;
    }

    /**
     * 
     * @param estado
     * @return
     */
    public boolean estaArdiendo(String estado) {
        boolean fuego = true;
        if (estado.equals("*")) {
            fuego = true;
        } else {
            fuego = false;
        }
        return fuego;
    }

    /**
     * 
     */
    public void prender() {
        // cambia el estado a ardiendo si esaba intacta y es consumible
        if (this.estado.equals(" ") && this.combustible > 0) {
            this.estado = "*";
        }
    }

    /**
     * 
     */
    public void marcarParaArder() {
        this.proximamenteArdiendo = true;
    }

    /**
     * 
     */
    public void aplicarSiguienteEstado() {
        // comprueba si la parcela esta marcada para arder
        // si sí, pone su estado en ardiendo y reestablece el flag proximamente ardiendo
        if (this.proximamenteArdiendo == true) {
            this.estado = "*";
            this.proximamenteArdiendo = false;
        }
    }

    /**
     * 
     * @param parcela
     */
    public void consumirTurno(String parcela) {
        // si la parcela esta ardiendo, resta 1 punto a su consumible
        // si consumible llega a 0. establecela en calcinada
        if (parcela.equals("*")) {
            this.combustible = combustible - 1;
        }
        if (this.combustible == 0 && (parcela.equals("T") || parcela.equals("m"))) {
            // parcela no puede ser agua(a), cortafuegos(~) o roca(^)
            // o lo que es lo mismo, parcela = arbol (T)o matorral(m)
            this.estado = "#";
        }
    }

    /**
     * (non-Javadoc)
     * 
     * @see java.lang.Object#toString()
     */
    @Override
    public String toString() {
        if (this.estado.equals("*")) {
            return "*";
        } else if (this.estado.equals("#")) {
            return "#";
        } else {
            return this.tipoTerreno;
        }
    }
}// cierro la clase