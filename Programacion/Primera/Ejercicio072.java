/*
Meter en cadena2 el contenido de frase, sustituyendo la subcadena1 por la subcadena2,
cada vez que aparezca.
*/
package Primera;

public class Ejercicio072 {
    public static void main(String arg[]){
        char frase[] = {'H', 'o',' ', 'l', 'a', ',', ' ', 'c', 'a', 'm', 'p',' ', 'e', 'ó', 'n', 'b', 'H', 'o',' '};
        char subcad1[] = {'H', 'o',' '};
        char subcad2[] = {'X' ,'X' ,'X' ,'X' ,'X'};
        char cadena2[] = new char[150];
        int m = 0;

        for(int i = 0; i < frase.length; i++)
            if(frase[i] == subcad1[0]){
                int j = 1;
                while(j < subcad1.length && i + j < frase.length && subcad1[j] == frase[i + j])
                    j++;
                if(j == subcad1.length){
                    for(int z = 0; z < subcad2.length; z++)
                        cadena2[m++] = subcad2[z];
                    i += subcad1.length - 1;  // avanzar índice
                }
                else
                    cadena2[m++] = frase[i];
            }
            else
                cadena2[m++] = frase[i];

        System.out.println(cadena2);
    }
}
