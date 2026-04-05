/*
Cargar frase3 alternando las palabras de frase1 y frase2.
Cuando una de las frases termine, meteremos en frase3
el resto de palabras de la otra frase.
*/
package Primera;

public class Ejercicio085Orden {
    public static void main(String[] args) {
        String frase1 = "Habia vez circo alegraba el ";
        String frase2 = "una un que siempre corazon sin tener jamás ";
        String frase3 = "";
        
        int inicio1 = 0, inicio2 = 0;
        int fin1 = frase1.indexOf(" ") ;
        int fin2 = frase2.indexOf(" ") ;
        
        while ((fin1 != -1) && (fin2 != -1)) {
            
            frase3 = frase3.concat(frase1.substring(inicio1, fin1 + 1)); //coger habia y un espacio
            frase3 = frase3.concat(frase2.substring(inicio2, fin2 + 1));
            
            inicio1 = fin1 + 1; //La  siguiente palabra
            inicio2 = fin2 + 1;
            fin1 = frase1.indexOf(" ", inicio1);
            fin2 = frase2.indexOf(" ", inicio2);
        }
        
        //if(fin1 == -1){
        frase3 = frase3.concat(frase2.substring(inicio2));
       // } else {
        frase3 = frase3.concat(frase1.substring(inicio1));    
       // }
        
        
        System.out.println(frase3);
        
    }
    
}