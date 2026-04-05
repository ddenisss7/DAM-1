package Segunda.Ejercicio04;



public class Ejecutable {
    //Las constantes se escriben en mayusculas
    //El modficador static implica que el atributo 
    //al que se le aplica, puede ser accedido utilizando el nombre de la clase
    public static final int FILAS = 6;
    public static final int COLUMNAS = 8;

    
    public static void main(String[] args) throws Exception{
        Bombo bombo = new Bombo();
        int resultados[][] = new int[FILAS][COLUMNAS];
        
        for(int i = 0; i < resultados.length; i++)
            for(int j = 0; j < resultados[i].length; j++)
                resultados[i][j] = bombo.Sacabola();
            
         for(int i = 0; i < resultados.length; i++){
            for(int j = 0; j < resultados[i].length; j++)
                System.out.printf(" %d ", resultados[i][j]);
         System.out.println("");
         }
    }
    
}


