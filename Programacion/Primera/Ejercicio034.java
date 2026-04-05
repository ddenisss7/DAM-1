/*
Mostrar por pantalla el titulo de la pelicula mas y menos vista con el dia de la semana el mayor y menor
 */
package Primera;


public class Ejercicio034 {
    public static void main(String arg[]){
        int salas[][] = {
            {100, 20, 30, 40, 45, 80, 100},
            {50, 60, 70, 80, 85, 74, 64},
            {655, 100, 110, 120, 125, 477},
            {56, 100, 123, 120, 125, 477},         
       
        };

        


        String peliculas[] = {"Joker", "Soy nenvenka", "Cappitan Calzoncillos", "The notebook"};
        String dias[] = {"Lunes", "Martes", "Miercoles", "Jueves", "Viernes", "Sabado", "Domingo"};
      
        int posMaxFila = 0;
        int posMaxCol = 0;
        int posMinFila = 0;
        int posMinCol = 0;
        
        for(int i = 0; i < salas.length; i++){
             for(int j = 0; j < salas[i].length; j++){
                if(salas[i][j] > salas[posMaxFila][posMaxCol]){
                 posMaxFila = i;
                 posMaxCol = j;
             }
                
                if(salas[i][j] < salas[posMinFila][posMinCol]){
                 posMinFila = i;
                 posMinCol = j;
             }
          }
        }
        
     
    
   
        System.out.printf("La pelicula más taquillera es %s vista el %s con %d espectadores", peliculas[posMaxFila], dias[posMaxCol], salas[posMaxFila][posMaxCol]);
        System.out.println();
        System.out.printf("La pelicula menos taquillera es %s vista el %s con %d esppectadores", peliculas[posMinFila], dias[posMinCol], salas[posMinFila][posMinCol]);
    }
}
