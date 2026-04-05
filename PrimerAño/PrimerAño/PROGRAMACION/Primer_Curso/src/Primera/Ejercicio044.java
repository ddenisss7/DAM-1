/*
 * 
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio044 {
    public static void main(String arg[]){
        int v[]= {81,16,4,96,73,2,33,25};
        int aux;
        
        for(int j=1;j<v.length;j++){
            int i = j; // guardar posicion "pc"
            while(i>0 && v[i]<v[i-1]){ // "&&" sigue un orden
                //cambiar
                aux=v[i-1];
                v[i-1]=v[i];
                v[i]=aux;
                //atualizar i
                i--;
            }
        }    

        for(int j=0; j < v.length; j++)
            System.out.printf("%d ", v[j]);
        System.out.print("\n");
    }
}
