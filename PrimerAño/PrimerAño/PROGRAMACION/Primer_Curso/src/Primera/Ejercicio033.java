/*
 * Mostrar la pelicula mas/menos taquillera y el numero de entradas vendidas
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio033 {
    public static void main(String arg[]){
        int salas[/*sala*/][/*espectadores*/] = {{10, 20, 30, 40, 50, 200, 180},{50, 60, 70, 80, 80, 300, 198},
                                                    {90, 100, 110, 120, 130, 150, 120},{9, 199, 150, 180, 13, 100, 190}};
        String peliculas[] = {"Joker","Soy Nevenka", "Bufalo Kids", "Los destellos"};
        int total_pel[] = {0, 0, 0, 0};
        int pel_m = 0, pel_M = 0;
        for(int i=0; i <salas.length; i++){
            for(int j=0; j < salas[i].length; j++)
                total_pel[i]+=salas[i][j];
        }
        for(int i=0; i <total_pel.length; i++){
            if(total_pel[i]>total_pel[pel_M]){
                pel_M=i;
            }
            if(total_pel[i]<total_pel[pel_m]){
                pel_m=i;
            }
        }
        System.out.println("Mas ventas en "+peliculas[pel_M]+": "+total_pel[pel_M]);
        System.out.println("Menos ventas en "+peliculas[pel_m]+": "+total_pel[pel_m]);
    }
}
