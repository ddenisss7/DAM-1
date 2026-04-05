/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Primera;

/**
 *
 * @author Denis
 */
public class Ejercicio061 {
    public static void main(String arg[]){
        char frase[] = {'H', 'o',' ', 'l', 'a', ',', ' ', 'c', 'a', 'm', 'p',' ', 'e', 'ó', 'n', 'b'};
        char sustituir = 'a';
        char sustituto = 'x';
        
        sustituir(frase, sustituir, sustituto);
        
        System.out.println(frase);
        
    }
    
    public static void sustituir(char frase[], char sustituir, char sustituto){
        for(int i = 0; i < frase.length; i++){
            if(frase[i] == sustituir){
                frase[i] = sustituto;
            }
        }
    }
}
