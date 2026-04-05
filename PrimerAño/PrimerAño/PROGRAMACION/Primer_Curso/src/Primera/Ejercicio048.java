/*
 * 1. Implementar un metodo que reciva el array de salarios y devuelva un vector (6 int) con los salarios acumulados por mes. 
 * 2. Cuanto cobra cada empleado.
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio048 {
    
    public static void salario_semestre(int array[][], int vMesSal[]){
        for(int i=0; i < array.length; i++)
            for(int j=0; j < array[i].length; j++)
                vMesSal[j]+=array[i][j];
    }
    //los lenguajes orientados a objetos cumplen polimorfismo, motivo por el cual se puede poner des metodos con el mismo nombre, encapsulamiento y erencia.
    //el polimorfismo significa que se admiten los metodos que tengan la misma forma (cabecera: nombre y total de parametros)
    public static int[] salario_semestre(int array[][]){
        int vMesSal[] = {0, 0, 0, 0, 0, 0};
        for(int i=0; i < array.length; i++)
            for(int j=0; j < array[i].length; j++)
                vMesSal[j]+=array[i][j];
        return vMesSal;
    }
    
    public static void salario_empleado(int array[][], int vEmpSal[]){
        for(int i=0; i < array.length; i++)
            for(int j=0; j < array[i].length; j++)
                vEmpSal[i]+=array[i][j];
    }

    public static int[] salario_empleado(int array[][]){
        int vEmpSal[] = {0, 0, 0, 0};
        for(int i=0; i < array.length; i++)
            for(int j=0; j < array[i].length; j++)
                vEmpSal[i]+=array[i][j];
        return vEmpSal;
    }
    
    public static void main(String arg[]){
        int salarios[][] = {{700,900,1300,800,790,850}, {1000,950,1080,1070,1200,1100},
                            {1300,930,1200,1170,1000,1000}, {1500,1950,1880,1978,2200,2100}};
        String empleados[] = {"Javier Marias", "Antonio Muñoz", "Armando Guerra", "Manolo Lama"};
        String meses[] = {"Enero","Febrero","Marzo","Abril","Mayo","Junio"};
        
        int vacumMes[] = salario_semestre(salarios);
        int vMesSal[] = {0, 0, 0, 0, 0, 0};
        salario_semestre(salarios,vMesSal);
        for(int j=0; j < meses.length; j++)
            System.out.println(meses[j] + " | 1. " + vMesSal[j] + " | 2. " + vacumMes[j]);
        System.out.println();
        
        int vacumEmp[] = salario_empleado(salarios);
        int vEmpSal[] = {0, 0, 0, 0};
        salario_empleado(salarios,vEmpSal);
        for(int j=0; j < empleados.length; j++)
            System.out.println(empleados[j] + " | 1. " + vEmpSal[j] + " | 2. " + vacumEmp[j]);
        System.out.println();
    }
}
