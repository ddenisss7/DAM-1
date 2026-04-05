package Tercera.Ejercicio8;

import java.applet.Applet;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.util.ArrayList;

public class MazoJuego extends Mazo{
    public static final int POSICIONY = 200;
    public MazoJuego(int posX){
        super(posX, POSICIONY, Carta.ANCHURA, Carta.ALTURA);
    }
    public boolean anadir(Carta carta){
        if(cartas.isEmpty() || ((carta.getColor() != extraer().getColor()) && (carta.getValor()+1 == extraer().getValor()))){
            cartas.add(carta);
            recolocar();
            return true;
        }
        return false;
    }
    public void recolocar(){
        if(cartas.size() == 1)
            extraer().setPosicion(x, y);
        else
            extraer().setPosicion(x, this.extraer().y + 30);
    }
}
