package Segunda.Ejercicio12;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;


public class Raqueta extends Rectangle{
    public static final int VELX = 8;

    public Raqueta() {
        super(120, 270, 60, 10);
    }
    
    public void paint(Graphics dibujo){
        dibujo.setColor(Color.WHITE);
        dibujo.fillRect(x, y, width, height);
    }
    
     public void setX(int direccion){
        if(direccion == Arkanoid.DERECHA)
            x += VELX;
        else
            x -= VELX;
        
        //limtes para que no se salga
        if(x < 0) x = 0;
        if(x > 240) x = 240;
    }
    
}
