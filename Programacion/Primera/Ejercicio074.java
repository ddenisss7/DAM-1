/*
Eliminar de frase el caracter "a".
 */
package Primera;

public class Ejercicio074 {
    public static void main(String[] args) {
        char frase[] = {'H', 'o', 'l', 'a', ' ', 'c', 'a', 'm', 'p', 'e', 'ó', 'n'};
        char caracter = 'a';
        int pos = 0;
        
        int posFinal = frase.length -1;

        // Recorremos y copiamos solo los caracteres que NO son 'a'
        for (int i = 0; i < frase.length; i++) {
            if (frase[i] != caracter) {
                frase[pos++] = frase[i];
            }
        }

     
        for (int i = 0; i < pos; i++) {
            System.out.print(frase[i]);
        }
        
        
        
        //OTRA, TAMBIEN VALE EN EL EXAMEN ESTA
        System.out.println(" ");
        for (int i = 0; i < frase.length; i++) {
              if (frase[i] == caracter) {
                  for(int j=i; j< frase.length-1; j++)
                      frase[j] = frase[j+1];
                  frase[posFinal--] = ' ';
              }
         }
        
         System.out.println(frase);
    }
}

