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
public class Ejercicio055 {
    
    public static void mod(int t[][], int v[], int g[][]){
        for(int i= 0; i < t.length; i++)
            for(int j= 0; j < t[i].length; j++)
                g[i][j] = t[i][j] * v[i];
                
    }
    
    public static int[][] mod(int t[][], int v[]){
        int g[][] = new int[2][7];
        for(int i= 0; i < t.length; i++)
            for(int j= 0; j < t[i].length; j++)
                g[i][j] = t[i][j] * v[i];
                
        return g;
    }
    
    public static void main(String arg[]){
        int kilos[][] = {{5,6,9,23,7,14,0}, {16,8,4,33,15,21,2}};
        int precios[] = {6,7};
        int ganado[][] = new int[2][7];
        
        int ganado_int[][] = mod(kilos, precios);
        mod(kilos, precios, ganado);
        for(int i= 0; i < kilos.length; i++){
            System.out.println("Precio producto: " + precios[i] + "\nGanancias por dia: ");
            for(int j= 0; j <kilos[i].length; j++)
                System.out.print(ganado[i][j] + " " + ganado_int[i][j] + " | ");
            System.out.println();
        }
    }
}
