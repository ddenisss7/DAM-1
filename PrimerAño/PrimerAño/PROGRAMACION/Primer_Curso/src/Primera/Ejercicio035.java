/*
 * Mostrar el nombre del alumno/asignatura con mejor/peor calificacion y su media.
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio035 {
    public static void main(String arg[]){
        int notas[][] = {{7,9,3,8}, {10,9,9,8}, {9,10,7,1}, {3,10,5,6}, {8,5,4,5}};
        String alumnos[] = {"Javier Marias", "Antonio Muñoz", "Armando Guerra", "Manolo Lama", "Julia Sena"};
        String asignaturas[] = {"Prog", "L.Marcas", "BBDD", "Inglés"};
        double vAlumnosNota[] = {0, 0, 0, 0, 0};
        double vAsigNota[] = {0, 0, 0, 0};
        for(int i=0; i < notas.length; i++)
            for(int j=0; j < notas[i].length; j++){
                vAlumnosNota[i]+=notas[i][j];
                vAsigNota[j]+=notas[i][j];
            }
        int alum_M = 0, alum_m = 0;
        int asig_M = 0, asig_m = 0;
        for(int i=0; i < alumnos.length; i++)
            if(vAlumnosNota[i]>vAlumnosNota[alum_M])
                alum_M=i;
            else if(vAlumnosNota[i]<vAlumnosNota[alum_m])
                alum_m=i;            
        for(int i=0; i < asignaturas.length; i++)        
            if(vAsigNota[i]>vAsigNota[asig_M])
                asig_M=i;
            else if(vAsigNota[i]<vAsigNota[asig_m])
                asig_m=i;
        
        System.out.printf("Mejor Alumno: %s - Media %.2f\n",alumnos[alum_M],vAlumnosNota[alum_M]/asignaturas.length);        
        System.out.printf("Peor Alumno: %s - Media %.2f\n",alumnos[alum_m],vAlumnosNota[alum_m]/asignaturas.length);
        System.out.printf("Mejor Asignatura: %s - Media %.2f\n",asignaturas[asig_M],vAsigNota[asig_M]/alumnos.length);
        System.out.printf("Peor Asignatura: %s - Media %.2f\n",asignaturas[asig_m],vAsigNota[asig_m]/alumnos.length);        
    }
}
