/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio053 {
    
    public static void multiplicar(int v[][], int mult){
        for(int i= 0; i < v.length; i++)
            for(int j= 0; j < v.length; j++)
                v[i][j] *= mult;
    }
    
    public static void main(String arg[]){
        int tabla[][] = {{1,2,3,4}, {5,6,7,8}, {9,10,11,12}, {13,14,15,16}};
        int multiplicador = 4;
        multiplicar(tabla, multiplicador);
        for(int i= 0; i < tabla.length; i++){
            for(int j= 0; j <tabla.length; j++)
                System.out.print(tabla[i][j] + " ");
            System.out.println();
        }
            
    }
}
