/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Segunda.Ejercicio17;

import java.awt.Color;
import java.awt.Graphics;

public class Cactus extends Rectangulo {
    // Constantes
    public static final int VELOCIDAD = 5;
    public static final int ANCHO = 20;
    public static final int ALTO = 40;
    
    // Constructor
    public Cactus(int x) {
        // Llamamos al constructor de Rectangulo
        // La y será 300 - ALTO para que esté en el suelo
        super(Color.GREEN, x, 300 - ALTO, ANCHO, ALTO);
    }
    
    // Método para mover el cactus
    @Override
    public void update() {
        posX -= VELOCIDAD; // El cactus se mueve hacia la izquierda
    }
    
    // Método para comprobar si está fuera de la pantalla
    public boolean fueraDePantalla() {
        return posX + ancho < 0;
    }
    
    // Método para reiniciar el cactus
    public void reiniciar(int x) {
        this.posX = x;
    }
}