package Segunda.Ejercicio12;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;

public class Pelota extends Rectangle{
    int velX, velY;
    
    public Pelota() {
        super(150, 200, 9, 9);
        velX = -3;
        velY = -2;
    }
    
    public void paint(Graphics dibujo){
        dibujo.setColor(Color.WHITE);
        dibujo.fillOval(x, y, width, height);
    }
    
    public void update(Raqueta raqueta){
        x += velX;
        y += velY;
        if((x <= 0) || (x > (300 - width))) //hacer que rebote
            velX = -velX;
        
        if(y <= 0) //hacer que rebote solo por arriba (abajo has perdido)
            velY = -velY;
        
        if(this.intersects(raqueta))
            velY = -velY;
        
        
    }
}
