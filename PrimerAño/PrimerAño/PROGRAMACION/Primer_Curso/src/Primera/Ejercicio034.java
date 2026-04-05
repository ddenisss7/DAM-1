/*
 * Mostrar la pelicula y dia mas/menos vendida (valor maximo/minimo de toda la tabla)
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio034 {
    public static void main(String arg[]){
        int salas[/*sala*/][/*espectadores*/] = {{10, 20, 30, 40, 50, 200, 180},{50, 60, 70, 80, 80, 300, 198},
                                                    {90, 100, 110, 120, 130, 150, 120},{9, 199, 150, 180, 13, 100, 190}};
        String peliculas[] = {"Joker","Soy Nevenka", "Bufalo Kids", "Los destellos"};
        String dias[] = {"Lunes", "Martes", "Miercoles", "Jueves", "Viernes", "Sabado", "Domingo"};
        int pel_m = 0, pel_M = 0;
        int dia_m = 0, dia_M = 0;
        for(int i=0; i <salas.length; i++)
            for(int j=0; j < salas[i].length; j++){
                if(salas[i][j]>salas[pel_M][dia_M]){
                    pel_M=i;
                    dia_M=j;
                }
                if(salas[i][j]<salas[pel_m][dia_m]){
                    pel_m=i;
                    dia_m=j;
                }
            }    
        
        
         
        System.out.printf("Valor maximo: %d; Dia: %s; Pelicula: %s\n",salas[pel_M][dia_M],dias[dia_M],peliculas[pel_M]);
        System.out.printf("Valor minimo %d; Dia: %s; Pelicula: %s\n",salas[pel_m][dia_m],dias[dia_m],peliculas[pel_m]);
    }
}
