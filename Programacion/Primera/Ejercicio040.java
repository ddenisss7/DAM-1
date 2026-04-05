/*
En la tabla de goles se fuardan los que han metido esos 5 futbolistas
en las cuatro ultimas temporadas
Mostrar por pantalla la media de goles de cada jugador
No utilizar un vector auxiliar
 */
package Primera;

public class Ejercicio040 {
    public static void main(String arg[]){
        int goles[][] = {
            {18, 26, 24, 15, 23},
            {24, 26, 27, 27, 24},
            {26, 30, 21, 25, 12},
            {23, 32, 29, 28, 23},         
        };
        String futbolistas[] = {"Halaand", "Mbappe", "Vinicius", "Raphinha", "Lukebakio"};
        int totalGoles;
        int mediaGoles;
        
        // Recorremos cada jugador (columna)
        for(int j = 0; j < futbolistas.length; j++){
            totalGoles = 0;
            for(int i = 0; i < goles.length; i++){
                totalGoles += goles[i][j];
            }
            mediaGoles = totalGoles / goles.length;
            System.out.printf("%s ha marcado en total %d goles y su media de goles es %d%n", futbolistas[j], totalGoles, mediaGoles);
        }
    }
}
