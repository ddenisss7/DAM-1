/*
 * Mostrar la media de goles de cada jugador, sin vector auxiliar.
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio041 {
    public static void main(String arg[]){
        int goles[][] = {{18,20,13,14,23}, {15,26,7,18,13},
            {19,10,11,22,30}, {13,19,15,26,9}}; //en temporadas
        String futbolistas[] = {"Halland", "Mbappé", "Grizzman", "Yamal", "Williams"};
        double acum;
        
        for(int i=0; i < futbolistas.length; i++){
            acum = 0;
            for(int j=0; j < goles.length; j++)
                acum += goles[j][i];
            System.out.printf("%s ha tenido una media de %.2f goles por temporada\n", futbolistas[i], acum/goles.length);
        }    
    }
}
