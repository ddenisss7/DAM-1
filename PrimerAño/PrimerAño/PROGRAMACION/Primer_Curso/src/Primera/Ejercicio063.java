/*
 * 
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio063 {
    
    public static void mover(char f[], char suto[],int n){ //n marca el punto final del movimiento
        for(int i= f.length-(suto.length); i > n; i--)
            f[i+(suto.length)-1] = f[i];
            
    }
    
    public static void sustituir(char f[], char sir, char suto[]){
        int k;
        for(int i= 0; i < f.length; i++){
            if(f[i] == sir){
                mover(f,suto,i);
                k = i;
                for(int j= 0; j < suto.length; j++){
                    f[k++] = suto[j];
                }    
            }    
        }
    }
    
    
    public static void main(String arg[]){
        char frase[] = {'E','n',' ','u','n',' ','l','u','g','a','r',
            ' ','d','e',' ','l','a',' ','M','a','n','c','h','a'};
        char sustituir = 'u';
        char sustituto[] = {'X','X','V'};
        char frase2[] = new char[100];
        for(int i= 0; i < frase.length; i++)
            frase2[i] = frase[i];
       
        sustituir(frase2,sustituir,sustituto);
        System.out.println(frase);
        System.out.println(frase2);
    }
}
