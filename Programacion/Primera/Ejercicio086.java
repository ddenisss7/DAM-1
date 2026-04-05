/*
Meter frase1 en frase 2, pero con los caracteres en orden inverso
 */
package Primera;


public class Ejercicio086 {
     public static void main(String[] args) {
        String frase1 = "Habia una vez un circo que alegraba siempre el corazón";
        String frase2 = "";
       
        
        //Lo hago devolviendo un caracter desde el final
        for (int i = frase1.length() - 1; i >= 0; i--) {
            frase2  += frase1.charAt(i);
            
            //tambien se puede:
            //frase2 = frase2.concat(Character.toString(frase1.charAt(i)));
        }
        
        System.out.println(frase2);
        
     }
}
