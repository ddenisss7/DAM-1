/*
 
 */
package Tercera.Ejercicio08;

import java.applet.Applet;
import java.awt.Graphics;

public class MazoSecundario extends Mazo{
    public static final int POSX = 120;
    public static final int POSY = 5;
    
    public MazoSecundario(){
        super(POSX, POSY, Carta.ANCHURA, Carta.ALTURA);
    }
    
    public boolean anadir(Carta carta){
        cartas.add(carta);
        return true;
    }
    
    public void recolocar(){
        this.extraer().update(POSX, POSY);
    }

    public void paint(Graphics g, Applet s){
        for(Carta carta : cartas)
            carta.paint(g, s);
    }
    
}
