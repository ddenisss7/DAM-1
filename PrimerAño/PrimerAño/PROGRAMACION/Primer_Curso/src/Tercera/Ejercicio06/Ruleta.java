/*
 
 */
package Tercera.Ejercicio06;

import java.applet.Applet;
import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.Color;
import java.awt.Event;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.HeadlessException;
import java.awt.Image;
import java.awt.Panel;
import java.util.ArrayList;

public class Ruleta extends Applet{
    public static final int FILAS = 12;
    public static final int COLUMNAS = 3;
    public static final int NUMJUGADAS = 10;
    Image imagen;
    Graphics noseve;
    Casilla casillas[][];
    public int rojos[] = {1, 3, 5, 7, 9, 12, 14, 16, 18, 19, 21, 23, 25, 27, 30, 32, 34, 36};
    Image imagenes[];
    ArrayList<Ficha> fichas[];
    Ficha activa;
    public int valores[] = {1, 5, 10, 25, 50, 100, 500, 1000, 5000, 10000};
    Button boton;
    int numSuerte;
    int jugadas[];
    ArrayList<Integer> lRojos;
    int dinero = 1000000;
    int dineroApostado;
    int dineroGanado;
    
    public void init() {
        imagen = this.createImage(400, 800);
        noseve = imagen.getGraphics();
        
        setup();
        
        casillas = new Casilla[FILAS][COLUMNAS];
        
        lRojos = new ArrayList<Integer>();
        
        for(int i=0; i < rojos.length; i++)
            lRojos.add(new Integer(rojos[i]));
        
        for(int i=0; i < casillas.length; i++)
            for(int j=0; j <casillas[i].length; j++)
                if(lRojos.contains(new Integer(((COLUMNAS*i)+j+1))))
                    casillas[i][j] = new Casilla((210 + (Casilla.TAM*j)), (50 + (Casilla.TAM*i)), Color.red, ((COLUMNAS*i)+j+1));
                else
                    casillas[i][j] = new Casilla((210 + (Casilla.TAM*j)), (50 + (Casilla.TAM*i)), Color.black, ((COLUMNAS*i)+j+1));
        
        imagenes = new Image[NUMJUGADAS];
        for(int i=0; i < NUMJUGADAS; i++)
            imagenes[i] = getImage(getCodeBase(), "Tercera/Ejercicio06/Fichas/ficha" + (i+1) + ".png" ); 
        
        fichas = new ArrayList[NUMJUGADAS];
        
        for(int i=0; i < NUMJUGADAS; i++){
            fichas[i] = new ArrayList<Ficha>();
            fichas[i].add(new Ficha(100, 50+(i*Ficha.TAM), valores[i], imagenes[i]));
        }
        
        jugadas = new int[NUMJUGADAS];
                
        this.setSize(400, 800);
    }

    public void setup() throws HeadlessException {
        Panel panel = new Panel();
        panel.setBackground(Color.green);
        boton = new Button("Jugar !");
        panel.add(boton);
        this.setLayout(new BorderLayout());
        this.add("North", panel);
    }
    
    public void update(Graphics g) {
        paint(g);
    }
    
    public void paint(Graphics g){
        noseve.setColor(Color.GREEN);
        noseve.fillRect(0, 0, 400, 800);
        
        mostrarCasillas();
        
        mostrarFichas(); 
        
        mostrarVector();
        
        mostrarDinero();
        
        g.drawImage(imagen, 0, 0, this);
    }

    public void mostrarDinero() {
        noseve.setColor(Color.black);
        noseve.setFont(new Font("ComicSans", Font.PLAIN, 20));
        
        noseve.drawString("En esta jugada estás apostando: "+dineroApostado, 20, 730);
        
        noseve.drawString("Dinero = "+dinero, 20, 700);
        
        noseve.drawString("En esta jugada has ganado: "+(dineroGanado-dineroApostado), 20, 760);
    }

    public void mostrarCasillas() {
        for(int i=0; i < casillas.length; i++)
            for(int j=0; j <casillas[i].length; j++)
                casillas[i][j].paint(noseve);
    }

    public void mostrarFichas() {
        for(int i=0; i < NUMJUGADAS; i++)
            for (Ficha ficha : fichas[i])
                ficha.paint(noseve, this);
    }

    public void mostrarVector() {
        Color color = Color.BLACK;

        for(int i=0; i < NUMJUGADAS; i++){
            color = (lRojos.contains(new Integer(jugadas[i]))) ? Color.RED : Color.BLACK;
            noseve.setColor(color);
            noseve.setFont(new Font("TimesRoman", Font.PLAIN, 24));
            noseve.drawString(""+jugadas[i], 40, 80+(50*i));
        }
        
        noseve.setColor(color);
        noseve.setFont(new Font("TimesRoman", Font.PLAIN, 40));
        noseve.drawString(""+numSuerte, 60, 580);
        
        if(color == Color.RED){
            noseve.setColor(Color.BLACK);
            noseve.setFont(new Font("TimesRoman", Font.PLAIN, 20));
            noseve.drawString("ROJO", 60, 640);
        }else{ 
            noseve.setFont(new Font("TimesRoman", Font.PLAIN, 20));
            noseve.drawString("NEGRO", 60, 640);            
        }  
        
        noseve.setFont(new Font("TimesRoman", Font.PLAIN, 20));
        noseve.setColor(Color.black);
        
        if(numSuerte%2 == 0)
            noseve.drawString("PAR", 60, 615);
        else
            noseve.drawString("IMPAR", 60, 615);
        
        if(numSuerte <= 18)
            noseve.drawString("FALTA", 60, 665);
        else
            noseve.drawString("PASA", 60, 665);
        
    }
    
    public boolean mouseDown(Event ev, int x, int y){
        for(int i=0; i < NUMJUGADAS; i++)
            for (Ficha ficha : fichas[i])
                if(ficha.contains(x, y)){
                    activa = ficha;
                    fichas[i].add(new Ficha(100, 50+(i*Ficha.TAM), valores[i], imagenes[i]));
                    break;
                }

        return true;
    }
    
    public boolean mouseDrag(Event ev, int x, int y){
        if(activa != null){
            activa.update(x, y);
            repaint();
        }
        return true;
    }
    
    public boolean mouseUp(Event ev, int x, int y){
        if(activa != null){
            activa.apostar(casillas);

            dineroApostado = 0;
            for(int i=0; i < NUMJUGADAS; i++)
                for (Ficha ficha : fichas[i])
                    if(!ficha.getApuesta().isEmpty()){
                        dineroApostado += ficha.getPrecio();
                    }

            activa = null;
            repaint();
        }
        
        return true;
    }
    
    public boolean action(Event ev, Object obj){
        if(ev.target instanceof Button){
            numSuerte = (int)(Math.random()* 37);
            for(int i=0; i < NUMJUGADAS-1; i++)
                jugadas[i] = jugadas[i+1]; 
            jugadas[NUMJUGADAS-1] = numSuerte;
            
            dineroGanado = 0;
            for(int i=0; i < NUMJUGADAS; i++)
                    for (Ficha ficha : fichas[i])
                        if(ficha.getApuesta().contains(new Integer(numSuerte)))
                            dineroGanado = ((ficha.getPrecio()*36)/ficha.getApuesta().size());
                            
            dinero += (dineroGanado - dineroApostado); 
                       
            repaint();
        }

        return true;
    }
}