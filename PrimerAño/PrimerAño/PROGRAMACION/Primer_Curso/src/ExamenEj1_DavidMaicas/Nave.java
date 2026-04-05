/*
CLASE DE LAS NAVES
 */
package ExamenEj1_DavidMaicas;

import java.awt.Color;
import java.awt.Graphics;

public class Nave {
    int x, y;
    int ancho, alto;
    Color color;
    int velocidad = 3;
    int direccion = 1; 
    
    public Nave(int x, int y, Color color) {
        this.x = x;
        this.y = y;
        this.ancho = 30;
        this.alto = 30;
        this.color = color;
    }
    
    public void dibujar(Graphics g) {
        g.setColor(color);
        g.fillRect(x, y, ancho, alto);
    }
    
    public void mover(int limiteDerecho) {
        x += velocidad * direccion;
        
        
        if (x <= 0 || x + ancho >= limiteDerecho) {
            direccion *= -1;
        }
    }
    
    public void aumentarTamano() {
        int incremento = 5;
        ancho += incremento;
        alto += incremento;
        
       
        x -= incremento / 2;
        y -= incremento / 2;
    }
}