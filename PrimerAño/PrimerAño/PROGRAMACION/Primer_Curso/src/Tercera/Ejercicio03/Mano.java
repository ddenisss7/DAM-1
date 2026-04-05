/*

 */
package Tercera.Ejercicio03;

import java.applet.Applet;
import java.awt.Graphics;
import java.util.ArrayList;

public class Mano {
    ArrayList<Carta> cartas;
    Baraja baraja;
    int posY;
    
    public Mano(int posY){
        cartas = new ArrayList<Carta>();
        this.posY = posY;
    }
    
    public void paint(Graphics g, Applet bj){
        for(int i = 0; i < cartas.size(); i++){
            cartas.get(i).setPosY(posY);
            cartas.get(i).setPosX(150 + (i*40));
            cartas.get(i).paint(g, bj);
        }
    }
    
    public void recibirCarta(Carta carta){
        cartas.add(carta);
    }
    
    public int puntuacion(){
        int pts = 0;
        boolean as = false;
        for (Carta carta : cartas){
            pts += carta.valor;
            if(carta.valor == 1) as = true;
        }
        if(as && pts <= 11) pts += 10;
        return pts;
    }
    
    public boolean seHaPasado(){
        return puntuacion() > 21;
    }
    
    public boolean menor17(){
        return puntuacion() < 17;
    }
}
