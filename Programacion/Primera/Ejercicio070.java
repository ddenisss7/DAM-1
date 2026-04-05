/*
meter frase en cadena2, pero sus caractereses se alojaran orden inverso
 */
package Primera;


public class Ejercicio070 {
    public static void main(String arg[]){
        char frase[] = {'H', 'o',' ', 'l', 'a', ',', ' ', 'c', 'a', 'm', 'p',' ', 'e', 'ó', 'n', 'b'};
        char cadena2[] = new char[150];
        
        for(int i=0; i< frase.length ; i++){
           

            
            cadena2[i] = frase[frase.length - 1 - i]; 
            
         
        }
        System.out.println(cadena2);
    }
}
