package Segunda.Ejercicio13;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;
    

public class Pajaro extends Rectangle{
    public static final int GRAVEDAD = 2;
    public static final int SALTO = -20;
    
    public Pajaro() {
        super(10, 0, 15, 15);
    }
    
    public void paint(Graphics gg){
        gg.setColor(Color.YELLOW);
        gg.fillRect(x, y, width, height);
    }

    public void update(){
        y += GRAVEDAD;
    }
    
    public void saltar(){
        y += SALTO;    
    }
    
    public boolean colision(Columna columna){
        if(this.intersects(columna.rect1) || this.intersects(columna.rect2)) //colision con con columna
            return true;
        return false;
        
    }
    
}