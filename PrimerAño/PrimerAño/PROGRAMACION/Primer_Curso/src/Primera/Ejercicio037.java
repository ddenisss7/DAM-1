/*
 * Mostrar empleado que cobra mas/menos y su media
 * Mostrar mes que se cobra mas/menos y su medi
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio037 {
    public static void main(String arg[]){
        int salarios[][] = {{700,900,1300,800,790,850}, {1000,950,1080,1070,1200,1100},
                            {1300,930,1200,1170,1000,1000}, {1500,1950,1880,1978,2200,2100}};
        String empleados[] = {"Javier Marias", "Antonio Muñoz", "Armando Guerra", "Manolo Lama"};
        String meses[] = {"Enero","Febrero","Marzo","Abril","Mayo","Junio"};
        double vEmpSal[] = {0, 0, 0, 0};
        double vMesSal[] = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        for(int i=0; i < salarios.length; i++)
            for(int j=0; j < salarios[i].length; j++){
                vEmpSal[i]+=salarios[i][j];
                vMesSal[j]+=salarios[i][j];
            }
        int emp_M = 0, emp_m = 0;
        int mes_M = 0, mes_m = 0;
        for(int i=0; i < empleados.length; i++)
            if(vEmpSal[i]>vEmpSal[emp_M])
                emp_M=i;
            else if(vEmpSal[i]<vEmpSal[emp_m])
                emp_m=i;            
        for(int i=0; i < meses.length; i++)        
            if(vMesSal[i]>vMesSal[mes_M])
                mes_M=i;
            else if(vMesSal[i]<vMesSal[mes_m])
                mes_m=i;
        
        System.out.printf("Mejor Empleado: %s - Media %.2f\n",empleados[emp_M],vEmpSal[emp_M]/meses.length);        
        System.out.printf("Peor Empleado: %s - Media %.2f\n",empleados[emp_m],vEmpSal[emp_m]/meses.length);
        System.out.printf("Mejor Mes: %s - Media %.2f\n",meses[mes_M],vMesSal[mes_M]/empleados.length);
        System.out.printf("Peor Mes: %s - Media %.2f\n",meses[mes_m],vMesSal[mes_m]/empleados.length);       
    }  
}
