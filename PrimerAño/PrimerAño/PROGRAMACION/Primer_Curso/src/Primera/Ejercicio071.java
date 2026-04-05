/*
 * frase2[] = frase[] + sub_cambio[] si sub_cambiar[]
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio071 {
        
    public static void main(String arg[]){
        char frase[] = {'e','n',' ','u','n',' ','l','u','g','a','r',
            ' ','e','n',' ','l','a',' ','M','a','n','c','h','a',' '};
        char sub_cambiar[] = {'e','n',' '};
        char sub_cambio[] = {'x','x','x','x','x'};
        char frase2[] = new char[50];
        
        //Busqueda de sub_cambiar[]
        int x = 0;
        for(int i= 0; i < frase.length /*- sub_cambiar.length*/; i++){
            if(sub_cambiar[0] == frase[i]){
                int j = 1;
                while(j < sub_cambiar.length && sub_cambiar[j] == frase[i+j]){ //i es la posicion y j el desplazamiento
                    j++;
                }
                if(j == sub_cambiar.length){
                    for(int z = 0; z < sub_cambio.length; z++)
                        frase2[x++] = sub_cambio[z];
                    i+=sub_cambiar.length-1;
                }else
                    frase2[x++] = frase[i];
            }else
                frase2[x++] = frase[i];
        }
        
        
        
        System.out.println(frase2);
     }
}
