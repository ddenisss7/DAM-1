/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Primera;

/**
 *
 * @author dmaic
 */
public class Ejercicio092 {
    public static void main(String args[]){
        mostrarFrase(5);
    }
    public static void mostrarFrase(int a){
        if(a > 0){
            System.out.println("mostrarFrase(" + a + ")");
            mostrarFrase(a-1);
            System.out.println("mostrarFrase(" + a + ")");
        }
        
    }
    
}
