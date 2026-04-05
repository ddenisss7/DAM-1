package EXAMENNDOSDENISBANNOV.Ejercicio2;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;

public class Circulo extends Rectangle {
    int velX;
    int velY;
    Color color;
    Color colores[] = {Color.RED, Color.YELLOW, Color.MAGENTA, Color.PINK, Color.ORANGE};
    
      public Circulo(int x, int y, int diametro) {
        super(x, y, diametro, diametro); 
        color = colores[(int)(Math.random()*colores.length)];
            velX = (int)(Math.random() * 11) - 5;
            velY = (int)(Math.random() * 11) - 5;
      }
        public void update() {
        x += velX;
        y += velY;

        if (x <= 0 || x >= (300 - width)) velX = -velX;
        if (y <= 0 || y >= (300 - height)) velY = -velY;
    }

    public void paint(Graphics g) {
        g.setColor(color);
        g.fillOval(x, y, width, height); 
    }
}

    

