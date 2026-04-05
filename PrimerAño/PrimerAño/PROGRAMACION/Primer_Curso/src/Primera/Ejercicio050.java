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
public class Ejercicio050 {
    /*
    public static void burbuja_ordena(int tabla[][]){
        int aux;
        for(int k= 0; k < tabla.length-1; k++)
            for(int i= 0; i < tabla[k].length-1; i++)
                for(int j=tabla[k].length-1; j > i; j--)
                    if(tabla[k][j]<tabla[k][j-1]){
                        aux=tabla[k][j-1];
                        tabla[k][j-1]=tabla[k][j];
                        tabla[k][j]=aux;
                    }
    }
    */
    
    public static void burbuja_ordena(int v[]){
        int aux;
        for(int i= 0; i < v.length-1; i++)
            for(int j=v.length-1; j > i; j--)
                if(v[j]<v[j-1]){
                    aux=v[j-1];
                    v[j-1]=v[j];
                    v[j]=aux;
                }
    }
    
    public static void main(String arg[]){
        int salarios[][] = {{700,900,1300,800,790,850}, {1000,950,1080,1070,1200,1100},
                            {1300,930,1200,1170,1000,1000}, {1500,1950,1880,1978,2200,2100}};
        //burbuja_ordena(salarios);
        for(int i= 0; i < salarios.length; i++)
            burbuja_ordena(salarios[i]);
        
        for(int i= 0; i < salarios.length; i++){
                for(int j=0; j < salarios[i].length; j++)
                    System.out.print(salarios[i][j] + " ");
                System.out.println();
        }
    }
}
