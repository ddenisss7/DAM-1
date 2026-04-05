/*
Implementar un metodo al que se lase una matriz 3*3 de enteros y
devuelva otra matriz de 3*3 con los valores de la matriz original rotados 90ª.
 */
package Primera;

public class Ejercicio103 {
    public static void main(String arg[]){
        
        int matriz[][] = {{1,2,3},
                         {4, 5, 6},
                         {7, 8, 9}};
        
        
        matriz = NoventaGrados(matriz);
        
        //o int matrizNueva = NoventaGrados(matriz);
        
        for(int x = 0; x < matriz.length; x++){
            for(int z = 0; z < matriz[x].length; z++){
              System.out.print(matriz[x][z]);
              
            }
            System.out.println();
        }
        
        
        
        }

    public static int[][] NoventaGrados(int[][] matriz) {
        
        int tablaGuardar[][] = new int[3][3];
        
        for(int i = 0; i < matriz.length; i++){
            for(int j = 0; j < matriz[i].length; j++){
                
                //0|2, 1|2, 2|2, 1|2... 
                  tablaGuardar[j][matriz.length - 1 - i] = matriz[i][j]; // Copiamos matriz[i][j] en tablaGuardar, invirtiendo el índice de fila (2 - i).
                                                             // Esto forma una rotación de la matriz original de 90 grados en sentido horario.
            }    
        }
            
        return tablaGuardar;
        }
    }
        
        
    

