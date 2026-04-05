/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Segunda.Ejercicio11;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;


public class Pelota extends Rectangle{
    Color color;
    Color colores[] = {Color.RED, Color.YELLOW, Color.MAGENTA, Color.PINK, Color.ORANGE};
    int velX, velY;
    
    public Pelota() {
        super((int)(Math.random()*250), (int)(Math.random()*250), 0, 0);
        int radio = (int)(Math.random() * 30) + 20;
        this.setSize(radio, radio);
        
        //color random
        color = colores[(int)(Math.random()*colores.length)];
        
        //entre mas 5 y menos 5 hay 11 numeros
        velX = (int)(Math.random() * 11) -5;
        velY = (int)(Math.random() * 11) -5;
    }

    public void paint(Graphics dibujo){
        dibujo.setColor(color);
        dibujo.fillOval(x, y, width, height);
        
    }
    
    public void actualizar(){
        this.x += this.velX;
        this.y += this.velY;
        if((x <= 0) || (x >= 300-width))
            velX = -velX;
        if((y <= 0) || (y >= 300 - height))
            velY = -velY;
    }
    
}
