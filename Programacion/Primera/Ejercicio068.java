/*
Cargar en frase 2 con el contendio de frase 1, sustituyendo cada caracter por la subacadena
 */
package Primera;


public class Ejercicio068 {
     public static void main(String arg[]){
    char frase1[] = {'H','o',' ','l','a',',',' ','c','a','m','p',' ','e','o','n','b'};
        char sustituir = 'a';
        char sustituto[] = {'A','B','C', 'D', 'E'};
        char frase2[] = new char[150];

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

    
        for(int i = 0; i < longitud; i++){
            System.out.print(frase2[i]);
        }
        
        
        // Tambien se puede
        
 for(int i = 0; i<frase2.length; i++)
     frase2[i] = ' ';
    
 
 
 for(int i = 0, j = 0; i < frase1.length; i++, j++)
      if(frase1[i] != sustituir){
                frase2[j] = frase1[i];
      }
      else  {
                for(int z=0; z < sustituto.length; z++){
                    frase2[j++] = sustituto[z];
                j--;
                }
            }
    }
}

