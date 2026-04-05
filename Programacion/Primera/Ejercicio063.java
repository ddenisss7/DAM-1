/*
Sustituir un caracter por una cadena de caracteres,
pero sin utilizar una cadena auxiliar.
*/
package Primera;

public class Ejercicio063 {
    public static void main(String arg[]) {
        char frase1[] = {'H','o',' ','l','a',',',' ','c','a','m','p',' ','e','o','n','b'};
        char sustituir = 'a';
        char sustituto[] = {'X','X','V'};
        char frase2[] = new char[100];

        // Copiar frase a frase2
        for(int i = 0; i < frase1.length; i++){
            frase2[i] = frase1[i];
        }

        int longitud = frase1.length;

        // Sustituir
        for(int i = 0; i < longitud; i++){
            if(frase2[i] == sustituir){
                
                frase2[i] = sustituto[0];

                for(int j = 1; j < sustituto.length; j++){
                    
                    for(int x = longitud; x > i + j; x--){
                        frase2[x] = frase2[x - 1];
                    }

                    frase2[i + j] = sustituto[j];
                    longitud++;
                }
            }
        }

        // ✅ Imprimir solo hasta donde hay texto real
        for(int i = 0; i < longitud; i++){
            System.out.print(frase2[i]);
        }
    }
}
