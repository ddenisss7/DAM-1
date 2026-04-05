/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Primera;

public class EjercicioRepaso01 {
    public static void main(String[] args) {
    // DATOS DE ENTRADA
    int[] vectorOriginal = {12, 5, 7, 14, 33, 2, 8, 90, 21, 5};
    
    // Preparar vectores destino (les damos tamaño 10 por seguridad, 
    // aunque queden huecos vacíos al final, o puedes contar primero)
    int[] pares = new int[10];
    int[] impares = new int[10];
    
    // --- TU CÓDIGO AQUI ---
    // 1. Recorre vectorOriginal.
    // 2. Si es par, mételo en 'pares' y aumenta un contador de pares.
    // 3. Si es impar, mételo en 'impares' y aumenta un contador de impares.
    // 4. Imprime los resultados.
    
    int par = 0;
    int impar = 0;
    
    for(int i = 0; i < vectorOriginal.length; i++){
        //si quieres que no salgan 0, cuando no sea crea otro indice aparte para imprimir
        if(vectorOriginal[i] % 2 == 0){
            par++;
            pares[i] = vectorOriginal[i];
        } else {
            impar++;
            impares[i] = vectorOriginal[i];
        }
        
    }
    
    for(int j = 0; j < vectorOriginal.length; j++){
        System.out.printf("Estos son los pares: %d, y estos los impares: %d\n", pares[j], impares[j]);
    }
    
}
}
