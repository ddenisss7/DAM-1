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
public class Ejercicio063_ClaseCorreccion {
    public static void main(String arg[]){
        char frase[] = {'E','n',' ','u','n',' ','l','u','g','a','r',
            ' ','d','e',' ','l','a',' ','M','a','n','c','h','a'};
        char sustituir = 'n';
        char sustituto[] = {'X','Y','Z'};
        char frase2[] = new char[100];
        for(int i= 0; i < frase.length; i++)
            frase2[i] = frase[i];
        
        //Hecho en Clase
        int longitud = frase.length;
        
        int i = 0;
        while(i < longitud){
            if(frase2[i] == sustituir){
                frase2[i] = sustituto[0];
                for(int j= 1; j < sustituto.length; j++){
                    for(int x= longitud-1; x > i; x--){
                        frase2[x+1] = frase2[x];
                        //frase2[x] = sustituto[j]; (YZX)
                    }
                        longitud++;
                    frase2[i+j] = sustituto[j];                    
                }
            }    
            i++;
        }
        
        System.out.println(frase);
        System.out.println(frase2);
    }
}
