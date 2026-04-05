/*
Ley D'Hondt
 */
package Primera;


public class Ejercicio098 {
     public static void main(String[] arg) {
         final int ESCANOS = 7;
         String partidos[] = {"PSOE", "Sumar", "P.P" ,"VOX", "PAR"};
         int votos[] = {119421, 157420, 57398, 46645, 91978};
         int cocientes[] = {1, 1, 1, 1, 1};

                  
         for(int i = 0; i < ESCANOS; i++){
            int votosMax = 0;
            for(int j = 1; j < partidos.length; j++){
                if(votos[j] / cocientes[j] > votos[votosMax] / cocientes[votosMax]){
                    votosMax = j;
                }
            }  
             cocientes[votosMax]++;
         }
         
          for(int i = 0; i < partidos.length; i++){
            System.out.printf("El partido %s ha conseguido %d escaños. \n", partidos[i], cocientes[i]-1);
        }
         
     }
}
