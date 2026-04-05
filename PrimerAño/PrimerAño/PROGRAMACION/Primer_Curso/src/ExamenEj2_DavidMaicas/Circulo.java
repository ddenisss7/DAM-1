/*
CLASE PARA LOS CIRCULOS
 */
package ExamenEj2_DavidMaicas;

import java.awt.Color;
import java.awt.Graphics;


public class Circulo {
    int x, y;                // Posición del centro del círculo
    int radio = 30;          // Radio del círculo
    int numero = 1;          // Número actual (1-5)
    int velX, velY;          // Velocidad en cada eje
    Color color;             // Color del círculo
    
 
    public Circulo(int x, int y) {
        this.x = x;
        this.y = y;
        
        // LE HE METIDO BASTANTE VELOCIDAD PARA QUE TENGA ALGO DE GRACIA. 
        // SI PONES MAS DE DIEZ YA ES IMPOSIBLE 
        this.velX = (int)(Math.random() * 7) - 10;
        this.velY = (int)(Math.random() * 7) - 10;
        
        
        if (velX == 0 && velY == 0) {
            velX = 1;
        }
        
        // COLOR ALEATORIO PARA LOS CIRCULOS
        int r = (int)(Math.random() * 200) + 55;
        int g = (int)(Math.random() * 200) + 55;
        int b = (int)(Math.random() * 200) + 55;
        this.color = new Color(r, g, b);
    }
    
    // METODO DIBUJAR PARA CREAR LOS CÍRCULOS CON EL NÚMERO DE CLICKS EN SU INTERIOR
    public void dibujar(Graphics g) {
        
        g.setColor(color);
        g.fillOval(x - radio, y - radio, radio * 2, radio * 2);
        
        
        g.setColor(Color.BLACK);
        g.drawOval(x - radio, y - radio, radio * 2, radio * 2);
        
        // AQUI VA EL NUMERO
        g.setColor(Color.WHITE);
        g.drawString(Integer.toString(numero), x - 4, y + 5);
    }
    
    // ACTUALIZA LA POSICIÓN Y VA REBOTANDO EN LAS ESQUINAS
    public void mover(int ancho, int alto) {
        
        x += velX;
        y += velY;
        
        // CON ESTO REBOTA EMN LOS BORDES
        if (x - radio <= 0 || x + radio >= ancho) {
            velX = -velX;
        }
        if (y - radio <= 0 || y + radio >= alto) {
            velY = -velY;
        }
        
        // NO SALIR DE LA PANTALLA
        if (x - radio < 0) x = radio;
        if (x + radio > ancho) x = ancho - radio;
        if (y - radio < 0) y = radio;
        if (y + radio > alto) y = alto - radio;
    }
    
    /**
     COMPROBAR SI EL PUNTO ESTÁ DENTRO DEL CÍRCULO
     */
    public boolean contienePunto(int px, int py) {
    
        int distanciaX = px - x;
        int distanciaY = py - y;
        int distanciaCuadrado = distanciaX * distanciaX + distanciaY * distanciaY;


        return distanciaCuadrado <= radio * radio;
    }
    
    
    public boolean incrementarNumero() {
        numero++;
        return numero >= 5; 
    }
}
