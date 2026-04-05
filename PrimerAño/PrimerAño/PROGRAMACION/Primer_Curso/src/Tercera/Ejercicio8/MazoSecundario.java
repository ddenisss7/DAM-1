package Tercera.Ejercicio8;

import java.applet.Applet;
import java.awt.Graphics;
import java.util.ArrayList;

public class MazoSecundario extends Mazo{
    public static final int POSICIONX = 110;
    public static final int POSICIONY = 20;
    
    public MazoSecundario(){
        super(POSICIONX, POSICIONY, Carta.ANCHURA, Carta.ALTURA);
    }
    public boolean anadir(Carta c){
        cartas.add(c);
        return true;
    }
    public void recolocar(){
        this.extraer().setPosicion(POSICIONX, POSICIONY);
    }
}
