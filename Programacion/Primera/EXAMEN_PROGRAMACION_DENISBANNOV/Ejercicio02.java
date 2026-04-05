/*
Dado un String eliminar las palabras que contengan la letra ‘e’.
 */
package Primera.EXAMEN_PROGRAMACION_DENISBANNOV;

public class Ejercicio02 {

    public static void main(String[] args) {
        String frase = "en un lugar de La Mancha de cuyo nombre no quiero acordarme ";
        
        int inicio = 0;
        int fin = frase.indexOf(" "); 
        
        while(fin != -1){
            String palabra = frase.substring(inicio, fin);
            
            if(palabra.indexOf('e') == -1){
                 System.out.printf("%s ", palabra);
            }
            
            inicio = fin + 1;
            fin = frase.indexOf(" ", inicio);
        }

        System.out.println(); 
    }
}