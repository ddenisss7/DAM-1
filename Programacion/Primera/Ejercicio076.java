/*
Tenemos una cadena de caracteres cargada por palabras, cada palabra
está separada de la siguiente por un espacio en blanco.

Modificar la cadena de manera que cada palabra quede con su 
primer y ultimo caracter en mayuculas
 */
package Primera;


public class Ejercicio076 {
      public static void main(String arg[]) {
        char frase[] = {'m','a','n','n','n','a','n','a',' ','e','n','n','n','n',' ','l','a',' ','n','o','r','i','a', ' '};
        int inicio = 0, fin = 0;
            
            
            while(fin < frase.length){
                while(frase[fin] != ' '){
                    fin++;
                }
                frase[inicio] = Character.toUpperCase(frase[inicio]);
                frase[fin - 1] = Character.toUpperCase(frase[fin - 1]);
                inicio = fin = fin + 1;
            }
            
            System.out.println(frase);
            
      }
}

