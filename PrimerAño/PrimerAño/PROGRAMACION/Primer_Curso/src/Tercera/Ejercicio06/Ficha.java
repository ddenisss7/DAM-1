/*
 
 */
package Tercera.Ejercicio06;

import java.applet.Applet;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Rectangle;
import java.util.ArrayList;

public class Ficha extends Rectangle{
    public static final int TAM = 40;
    private int precio;
    public Image imagen;
    private ArrayList<Integer> apuesta;
    
    public Ficha(int posX, int posY, int pre, Image img){
        super(posX, posY, TAM, TAM);
        precio = pre;
        imagen = img;
        apuesta = new ArrayList<Integer>();
    }

    public void paint (Graphics g, Applet rul){
        g.drawImage(imagen, x, y, width, height, rul);
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public ArrayList<Integer> getApuesta() {
        return apuesta;
    }

    public void setApuesta(ArrayList<Integer> apuesta) {
        this.apuesta = apuesta;
    }
    
    public void update(int posX, int posY) {
        x = posX - (TAM/2);
        y = posY - (TAM/2);
    }

    public void apostar(Casilla casillas[][]){
        apuesta.clear(); //Vacía la lista antes de volverla a cargar
        for(int i=0; i < Ruleta.FILAS; i++)
            for(int j=0; j < Ruleta.COLUMNAS; j++)
                if(this.intersects(casillas[i][j])){
                    apuesta.add(new Integer (casillas[i][j].getValor()));
                }
    }
}
