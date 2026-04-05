/*
 * Implementar metodo que sume los elementos de un vector unidimensional de enteros y devuelva un entero con la suma.
 * Desde main se llama una vez por empleado y se muenstra nombre y suma de sus salarios.
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio052 {
    public static int suma(int v[]){
        int acum = 0;
        for(int i= 0; i < v.length; i++)
            acum += v[i];
        return acum;
    }
    
    public static void main(String arg[]){
        int salarios[][] = {{700,900,1300,800,790,850}, {1000,950,1080,1070,1200,1100},
                            {1300,930,1200,1170,1000,1000}, {1500,1950,1880,1978,2200,2100}};
        String empleados[] = {"Marcos","Lucas","Maria","Lucia"};
        int sumaSal;
        for(int i= 0; i < empleados.length; i++){
            sumaSal = suma(salarios[i]);
            System.out.println(empleados[i]+ " - " + sumaSal);
        }    
    }
}
