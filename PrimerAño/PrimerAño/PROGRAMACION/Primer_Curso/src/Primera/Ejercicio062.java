/*
 * 
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio062 {
    
    /*
    public static void sustituir(char f[], char sir, char suto[]){
        int j = 0;
        for(int i= 0; i < f.length; i++)
            if(f[i] == sir){
               f[i] = suto[j];
               j++;
               if(j == suto.length)
                   j = 0;
            }   
    }
    
    */
    
    public static char[] sustituir(char f[], char sir, char suto[]){
        char v[] = new char[f.length * suto.length];
        int k = 0;
        for(int i= 0; i < f.length; i++){
            if(f[i] == sir){
                for(int j= 0; j < suto.length; j++){
                    v[k++] = suto[j];
                    //k++;
                }    
            }else{
                v[k++] = f[i];
                //k++;
            }    
        }    
        return v;
    }
    
    
    public static void main(String arg[]){
        char frase[] = {'E','n',' ','u','n',' ','l','u','g','a','r',
            ' ','d','e',' ','l','a',' ','M','a','n','c','h','a'};
        char sustituir = 'a';
        char sustituto[] = {'X','X','V'};
        char v[] = sustituir(frase,sustituir,sustituto);
        
        System.out.println(v);
    }
}