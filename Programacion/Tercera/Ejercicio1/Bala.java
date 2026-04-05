package Tercera.Ejercicio1;

import java.awt.Color; 
import java.awt.Graphics; 
import java.awt.Rectangle; 
import java.util.ArrayList;

public class Bala extends Rectangle{ 

    public static final int VELY = -5; 
    public Bala(int PosX){  
        super(PosX, 260, 5, 10); 
    }
    
    public void paint(Graphics g){ 
        g.setColor(Color.RED); 
        g.fillRect(x, y, width, height); 
    }
    
    // Lo cambiamos a void, ya no devuelve nada.
    // Solo dejamos que aumente su posición (el movimiento).
    // De las colisiones se encarga tu código de Juego.java
    public void update(ArrayList<Nave> naves){ 
        y += VELY; 
    }
}