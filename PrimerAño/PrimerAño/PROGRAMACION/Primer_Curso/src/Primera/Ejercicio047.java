/*
 * Implementar metodo que reciba un array bidimensional (int) y devuelva la suma de sus elemnetos
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio047 {
    public static int suma_total(int v[][]){
        int acum = 0;
        for(int i=0;i<v.length;i++)
            for(int j=0;j<v[i].length;j++)
                acum+=v[i][j];
        return acum;
    }
    
    public static void main(String arg[]){
        int salarios[][] = {{700,900,1300,800,790,850}, {1000,950,1080,1070,1200,1100},
                            {1300,930,1200,1170,1000,1000}, {1500,1950,1880,1978,2200,2100}};
        System.out.println(suma_total(salarios));
    }
}
