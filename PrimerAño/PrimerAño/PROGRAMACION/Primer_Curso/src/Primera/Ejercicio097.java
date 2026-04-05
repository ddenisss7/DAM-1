/*
Sacar los escaños de cada partido
 */
package Primera;

public class Ejercicio097 {
    public static void main(String args[]) {
        final int ESCANOS = 7;  // Número total de escaños a repartir
        String partidos[] = {"PP", "Psoe", "Bildu", "Javichan", "Mongo"};  // Partidos políticos
        int votos[] = {193100, 132000, 33000, 63600, 13000};  // Votos obtenidos por cada partido
        int cocientes[] = {1, 1, 1, 1, 1};  // Inicialización de cocientes (todos los partidos con un cociente de 1)
        int posMax;  // Variable para almacenar la posición del partido con mayor cociente

        // Repartir los 7 escaños
        for (int i = 0; i < ESCANOS; i++) {
            posMax = 0;  // Inicializamos posMax para encontrar el partido con el mayor cociente
            for (int j = 0; j < votos.length; j++) {
                // Calculamos el cociente de cada partido (votos / cociente)
                if ((votos[posMax] / cocientes[posMax]) < (votos[j] / cocientes[j])) {
                    posMax = j;  // Actualizamos posMax si encontramos un cociente mayor
                }
            }
            cocientes[posMax]++;  // Incrementamos el cociente del partido que ha ganado el escaño
        }

        // Imprimir el resultado de los escaños repartidos
        System.out.println("Resultado de los escaños:");
        for (int i = 0; i < partidos.length; i++) {
            System.out.println(partidos[i] + ": " + (cocientes[i] - 1) + " escaños");
        }
    }
}

    /**
       * 
       * String partidos[] = {"PP", "Psoe", "Bildu", "Javichan", "Mongo"};
        int votos[] = {193100, 132000, 33000, 63600, 13000};
        int escanosTotales = 10;
        int escanos[] = new int[partidos.length];
        
        int totalVotos = 0;
        for(int voto : votos){
            totalVotos += voto;
        }
    
        for(int i = 0; i < votos.length; i++){
            escanos[i] = votos[i] * escanosTotales/totalVotos;
        }
        
        System.out.println("Resultados de los escaños:");
        for (int i = 0; i < partidos.length; i++) {
            System.out.println(partidos[i] + ": " + escanos[i] + " escaños");
        }
    */    
        
    