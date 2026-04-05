/*
Muestra por pantalla el número de ocasiones en el que la subcadena
se encuentra dentro de frase.
 */
package Primera;


public class Ejercicio064 {
    public static void main(String[] arg){
       char frase[] = {'M','a','n','n','n','a','n','a',' ','e','n' ,'n' ,'n' ,'n', ' ','l','a',' ','n','o','r','i','a'};
       char subcadena[] = {'n', 'n', 'n'};
       int contador = 0;
       
       for(int i = 0; i < frase.length - subcadena.length; i++){
           if(frase[i] == subcadena[0]){
             int j=1;
             while((j < subcadena.length) && frase[i+j] == subcadena[j]){
                       j++;
               }
             if(j == subcadena.length) contador++;
           }
       }
  
       System.out.printf("Se encuentra %d veces \n", contador);

       
       
    }
}
