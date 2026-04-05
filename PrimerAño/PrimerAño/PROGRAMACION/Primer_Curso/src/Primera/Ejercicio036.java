/*
 * Sacar listado de dieces. Quien y en que asignatura
 */
package Primera;

/**
 *
 * @author usuario
 */
public class Ejercicio036 {
    public static void main(String arg[]){
        int notas[][] = {{7,9,3,8}, {10,9,9,8}, {9,10,7,1}, {3,10,5,6}, {8,5,4,5}};
        String alumnos[] = {"Javier Marias", "Antonio Muñoz", "Armando Guerra", "Manolo Lama", "Julia Sena"};
        String asignaturas[] = {"Prog", "L.Marcas", "BBDD", "Inglés"};
        for(int i=0; i < notas.length; i++)
            for(int j=0; j < notas[i].length; j++){
                if(notas[i][j]==10)
                    System.out.printf("%s en %s ha sacado un 10\n", alumnos[i], asignaturas[j]);
            }
    }    
}
