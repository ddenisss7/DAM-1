/*
Implementar un metodo que reciba una cadena de caracteres y sustituya
en ella un caracter por otra cadena de caracteres.
Lo haremos sobre una cadena de caracteres auuxiliar
 */
package Primera;

public class Ejercicio062 {
    public static void main(String arg[]) {
        char frase[] = {'H', 'o', ' ', 'l', 'a', ',', ' ', 'c', 'a', 'm', 'p', ' ', 'e', 'ó', 'n', 'b'};
        char sustituir = 'a';
        char sustituto[] = {'X', 'X', 'V'};
        char auxiliar[] = new char[100]; 

       sustituir(frase, sustituir, sustituto, auxiliar);

        for (int i = 0; i < auxiliar.length; i++) {
            System.out.print(auxiliar[i]);
        }
        System.out.println();
    }

public static void sustituir(char frase[], char sustituir, char sustituto[], char auxiliar[]) {
    int k = 0; 
    
    for (int i = 0; i < frase.length; i++) {
        if (frase[i] == sustituir) {
           
            for (int j = 0; j < sustituto.length; j++) {
                auxiliar[k] = sustituto[j];
                k++;
            }
        } else {
            auxiliar[k] = frase[i];
            k++;
        }
    }
    
}
}
