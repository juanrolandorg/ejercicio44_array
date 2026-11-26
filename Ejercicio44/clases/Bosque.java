package clases;
public class Bosque {
    //atributo
    private Parcela pablo[][]; //el new Parcela lo hago en el constructor del tiri
    private int filas;
    private int columnas;
    

    //creo el constructor
    public Bosque(int filas, int columnas){
        this.pablo = new Parcela [filas][columnas];
        this.filas = filas;
        this.columnas=columnas;
    }
    //voy omplementando los métodos

    /**
     * 
     */
    public void generarEcosistema(){
        //inicializo y creo una parcela por celda
        for(int i=0;i<pablo.length;i++){
            for(int j =0; j<pablo[0].length;j++){ //en este pongo pablo[0].lenght para que recorra la long de columna
                this.pablo[i][j] = new Parcela();
            }
        }
    }
    /**
     * 
     * @param fila
     * @param col
     * @return
     */
    public boolean inicializarIncendio(int fila, int col){
        boolean rayo = true;
        //comprueba las coordenadas que  estan dentro del tablero
        //si es combustible, le pega fuego y devuelve true; si no, devuelve false

        //primero pido las coordenadas pal rasho
        if(this.pablo[fila][col].equals("T")||this.pablo[fila][col].equals("m")){ 
            this.pablo[fila][col].prender();
            rayo = true;

        }else{rayo = false;}
        return rayo;
    }
    
    public void avanzarCiclo(){

    }


}
