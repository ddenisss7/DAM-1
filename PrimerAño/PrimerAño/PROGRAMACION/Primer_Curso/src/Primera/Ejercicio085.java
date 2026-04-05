/*
 * Escribir de forma alternativa
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio085 {
    public static void main(String arg[]){
        String frase1 = "Habia vez circo alegraba el "; 
        String frase2 = "una un que siempre corazon sin temer jamas ";
        String frase3 = "";
        
        int fin1 = frase1.indexOf(' '), fin2 = frase2.indexOf(' ');
        int inicio1 = 0, inicio2 = 0;
        /* Con alternador
        int k = 0;
        int alternador = 1;
        while(fin1 != -1 || fin2 != -1){ //Escritura frase3
            if(alternador%2 == 1 && fin1 != -1){  //Leer frase1 si toca
                frase3 = frase3.concat(frase1.substring(inicio1, fin1) + " ");
                inicio1 = fin1 +1;
                fin1 = frase1.indexOf(' ', inicio1);
                alternador++;
            }
            else if(fin2 == -1){ //Leer frase1 si frase2 no tiene mas palabras
                frase3 = frase3.concat(frase1.substring(inicio1));                
            }
            if(alternador%2 == 0 && fin2 != -1){ //Leer frase2
                frase3 = frase3.concat(frase2.substring(inicio2, fin2) + " ");
                inicio2 = fin2 +1;
                fin2 = frase2.indexOf(' ', inicio2);
                alternador++;
            }
            else if(fin1 == -1){ //Leer frase2 si frase1 no tiene mas palabras
                frase3 = frase3.concat(frase2.substring(inicio2));
            }
        }
        */
        
        // Sin alternador
        while(fin1 != -1 && fin2 != -1){
            frase3 = frase3.concat(frase1.substring(inicio1, fin1+1));
            frase3 = frase3.concat(frase2.substring(inicio2, fin2+1));    
            inicio1 = fin1 +1;
            fin1 = frase1.indexOf(' ', inicio1);
            inicio2 = fin2 +1;
            fin2 = frase2.indexOf(' ', inicio2);            
        }
        if(fin1 == -1)
            frase3 = frase3.concat(frase2.substring(inicio2));
        else
            frase3 = frase3.concat(frase1.substring(inicio1));
        System.out.println(frase3);
    }
}
