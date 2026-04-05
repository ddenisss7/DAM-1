/*
Eliminar la subcadena de la cadena, tantas veces como aparezca
*/
package Primera;

public class Ejercicio075 {
    public static void main(String arg[]) {
        char frase[] = {'M','a','n','n','n','a','n','a',' ','e','n','n','n','n',' ','l','a',' ','n','o','r','i','a'};
        char subcad[] = {'n','n','n'};
        int posFinal = frase.length; // tamaño lógico de la cadena

        for (int i = 0; i <= posFinal - subcad.length; i++) {
            if (frase[i] == subcad[0]) {
                int j = 1;
                while (j < subcad.length && frase[i + j] == subcad[j])
                    j++;
                if (j == subcad.length) {
                    // desplazamos los caracteres hacia la izquierda, eliminando la subcadena
                    for (int k = i; k < posFinal - subcad.length; k++)
                        frase[k] = frase[k + subcad.length];
                    posFinal -= subcad.length; //restamos 3 a la cadena
                    i--; // retrocede un paso para comprobar si hay otra coincidencia seguida
                }
            }
        }

        // Rellenamos el final con espacios (para que no queden caracteres antiguos)
        for (int i = posFinal; i < frase.length; i++)
            frase[i] = ' ';


        System.out.println(frase);
        
        
        
        //AGUSTIN
        int i = 0; //indicce 
        int longitud = frase.length;
        
        while(i < longitud - subcad.length){
        
            if(frase[i] == subcad[0]){
                
                int j = 1;
                
                while((j < subcad.length ) && (subcad[j] == frase[i + j ])){
                    j++;
                }
                
                //si se cumpla esta condicion, la subcadena esta dentri de frase
                if(j == subcad.length){
                    
                    for(int z = 0; z < subcad.length; z++){
                    
                        for(int x = i; x < longitud - 1; x++)
                            frase[x] = frase[x + 1];
                        frase[longitud-1] = ' ';
                        longitud--;
                        
                }
                    
                }
            }
        }
        
             System.out.println(frase);
        
        
    }
}
