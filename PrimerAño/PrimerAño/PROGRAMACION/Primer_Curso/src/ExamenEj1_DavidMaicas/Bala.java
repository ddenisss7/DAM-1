/*
CLASE PARA LA BALA O PROYECTIL
 */
package ExamenEj1_DavidMaicas;

import java.awt.Color;
import java.awt.Graphics;

public class Bala {
    int x, y;
    int ancho, alto;
    Color color;
    int velocidad = 5;
    
    public Bala(int x, int y, Color color) {
        this.x = x - 3;  
        this.y = y - 10; 
        this.ancho = 6;
        this.alto = 10;
        this.color = color;
    }
    
    public void dibujar(Graphics g) {
        g.setColor(color);
        g.fillRect(x, y, ancho, alto);
    }
    
    public void mover() {
        y -= velocidad; 
    }
}