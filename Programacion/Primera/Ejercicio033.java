/*
Mostrar por pantalla la pelicula mas taquillera con su numero de entradas vendidas
y mostrar la pelicula menos taquillera con su numero de entradas vendidas
 */
package Primera;


public class Ejercicio033 {
    public static void main(String arg[]){
        int salas[][] = {
            {10, 20, 30, 40, 45, 80, 0},
            {50, 60, 70, 80, 85, 74, 64},
            {655, 100, 110, 120, 125, 477},
            {56, 100, 123, 120, 125, 477},         
            {42, 100, 110, 432, 125, 354},         
            {652, 423, 123, 256, 644, 312}, 
            {452, 100, 525, 120, 542, 477}, 
       
        };

        
        double entradas[] = {0, 0, 0, 0, 0, 0, 0};

        String peliculas[] = {"Joker", "Soy nenvenka", "Cappitan Calzoncillos", "The notebook", "10 things I hate about you", "Invicto", "Creed"};
        
        for(int i = 0; i < salas.length; i++){
             for(int j = 0; j < salas[i].length; j++){
                 entradas[i] += salas[i][j];
             }
        }
        
        double entradasMayor = entradas[0];
        double entradasMenor = entradas[0];
        int peliculaMayor = 0;
        int peliculaMenor = 0;
        
        for(int i = 1; i < entradas.length; i++){
            if(entradasMayor < entradas[i]){
                entradasMayor = entradas[i];
                peliculaMayor = i;
            }
            
            if(entradasMenor > entradas[i]){
                 entradasMenor = entradas[i];
                 peliculaMenor = i;
                 
                
            }
        }
        
        System.out.printf("La pelicula más taquillera es %s con %.2f entradas vendidas", peliculas[peliculaMayor], entradasMayor);
        System.out.println();
        System.out.printf("La pelicula menos taquillera es %s con %.2f entradas vendidas", peliculas[peliculaMenor], entradasMenor);
    }
}
