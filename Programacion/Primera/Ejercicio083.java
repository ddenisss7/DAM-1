/*
1. Reemplazar una subcadena por ella misma en mayúsculas. Utilizando replace

2. Explicacion de concat.
 */
package Primera;


public class Ejercicio083 {
    public static void main(String arg[]) {
        String frase[] = {"en un lugar", "de la Mancha, de cuyo nombre", "no quiero acordarme"};
        String subCadena = "en";
        
        
        for(int i = 0; i < frase.length; i++){
             frase[i] = frase[i].replace(subCadena, subCadena.toUpperCase());
        }
        
        for(int i = 0; i < frase.length; i++){
        System.out.println(frase[i]);
        }
        
        //Devuelva dos strings concatenados
        frase[0] = frase[0].concat("HOLA");
        
        for(int i = 0; i < frase.length; i++){
        System.out.println(frase[i]);
        }
        
    }
}
