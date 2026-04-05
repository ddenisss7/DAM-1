/*
CLASE PARA LAS AMETRALLADORAS O PISTOLAS QUE VAN A COLISIONAR CON LAS NAVES
 */
package ExamenEj1_DavidMaicas;

import java.awt.Color;
import java.awt.Graphics;

public class Ametralladora {
    int x, y;
    int ancho, alto;
    Color color;
    
    public Ametralladora(int x, int y, Color color) {
        this.x = x;
        this.y = y;
        this.ancho = 40;
        this.alto = 30;
        this.color = color;
    }
    
    public void dibujar(Graphics g) {
        g.setColor(color);
        g.fillRect(x, y, ancho, alto);
        
        // LE METO UN CAÑON PORQUE QUEDA MUCHO MÁS CHULO QUE CON UN RECTÁNGULO NORMAL (IR PROBANDO)
        g.fillRect(x + ancho/2 - 5, y - 10, 10, 10);
    }
}