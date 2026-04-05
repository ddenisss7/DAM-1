/*

 */
package Tercera.Ejercicio06;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Rectangle;

public class Casilla extends Rectangle{
    public static final int TAM = 50;
    private int valor;
    Color color;
    
    public Casilla(int posX, int posY, Color color, int val){
        super(posX, posY, TAM, TAM);
        this.color = color;
        valor = val;
    }

    public int getValor() {
        return valor;
    }

    public void setValor(int valor) {
        this.valor = valor;
    }

    public void paint (Graphics g){
        g.setColor(color);
        g.fillOval(x+5, y+10, width-10, height-20);
        g.setColor(Color.white);
        g.drawRect(x, y, width, height);
        g.setFont(new Font("TimesRoman", Font.PLAIN, 24));
        g.setColor(Color.WHITE);
        g.drawString(""+valor, x+15, y+35);
    }
}
