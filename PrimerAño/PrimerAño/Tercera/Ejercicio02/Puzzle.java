/*
 Debemos cargar las imágenes en memoria ram y luego usar una variable para 
 que apunte a la dirección de memoria de la imágen

 getImage(ruta, nombre del archivo)
 getCodeBase() - devuelve la ruta de donde está tu código base
 */
package Tercera.Ejercicio02;

import java.applet.Applet;
import java.awt.Color;
import java.awt.Event;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Rectangle;

public class Puzzle extends Applet {
    public static final int PIEZAS = 25;
    public static final int FILAS = 5;
    
    Image imagen;
    Graphics noseve;
    Image imagenes[];
    Pieza piezas[];
    Pieza actual;
    Rectangle tablero[][];
    
    public void init() {
        imagen = this.createImage(700, 500);
        noseve = imagen.getGraphics();
        
        piezas = new Pieza[PIEZAS];
        imagenes = new Image[PIEZAS];
        
        for (int i=0; i < PIEZAS; i++){
            imagenes[i] = getImage(getCodeBase(), "Tercera/Ejercicio02/directorioImagenes/directorioImagenes/" + (i+1) + ".png");
            piezas[i] = new Pieza(imagenes[i], i);   
        }
        
        tablero = new Rectangle[FILAS][FILAS];
        for (int i=0; i < FILAS; i++)
            for (int j=0; j < FILAS; j++)
                tablero[i][j] = new Rectangle(j*Pieza.DIMENSION+20, i*Pieza.DIMENSION+90, Pieza.DIMENSION, Pieza.DIMENSION);
        
        this.setSize(700, 500);
    }
    
    public void update(Graphics g) {
        paint(g);
    }
    
    public void paint(Graphics g){
        noseve.setColor(Color.black);
        noseve.fillRect(0, 0, 700, 500);
        
        noseve.setColor(Color.WHITE);
        for (int i=0; i < FILAS; i++)
            for (int j=0; j < FILAS; j++)
                noseve.drawRect(tablero[i][j].x, tablero[i][j].y, tablero[i][j].width, tablero[i][j].height);
        
        for (Pieza pieza : piezas)
            pieza.paint(noseve, this);

        g.drawImage(imagen, 0, 0, this);
    }
    
    public boolean mouseDown(Event e, int x, int y){
        for (Pieza pieza : piezas)
            if (pieza.contains(x, y) && !pieza.isBloqueada())
                actual = pieza;
        return true;
    }
    
    public boolean mouseDrag(Event e, int x, int y){
        if(actual != null){
            actual.mover(x, y);
            repaint();
        }    
        return true;
    }
    
    public boolean mouseUp(Event e, int x, int y){
        if(actual != null){
            for (int i=0; i < FILAS; i++)
                for (int j=0; j < FILAS; j++)
                    if (tablero[i][j].intersects(actual))
                        if(actual.posicion == (i*FILAS) + j){
                            actual.setBloqueada(true);
                            actual.ajustar(tablero[i][j].x, tablero[i][j].y);
                            repaint();
                        }    
        }
        actual = null;
        return true;
    }
}