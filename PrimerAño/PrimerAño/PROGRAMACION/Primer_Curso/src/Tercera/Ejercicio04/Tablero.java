/*
 
 */
package Tercera.Ejercicio04;

import java.applet.Applet;
import java.applet.AudioClip;
import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.Color;
import java.awt.Event;
import java.awt.Graphics;
import java.awt.HeadlessException;
import java.awt.Image;
import java.awt.Point;
import java.net.MalformedURLException;
import java.net.URL;

public class Tablero extends Applet {
    public static final int TAM = 5;
    Image imagen;
    Graphics noseve;
    Image imagenes[][];
    Lugar lugares[][];
    Button start;
    Point blanco;
    AudioClip error, acierto, exito;
    
    public void init() {
        imagen = this.createImage(700, 500);
        noseve = imagen.getGraphics();
        imagenes = new Image[TAM][TAM];
        lugares = new Lugar[TAM][TAM];
        
        for (int i=0; i < TAM; i++)
            for (int j=0; j < TAM; j++){
                imagenes[i][j] = getImage(getCodeBase(), "Tercera/Ejercicio04/botonesysonidos/botones/" + ((i*TAM)+j+1) + ".gif"); 
                lugares[i][j] = new Lugar(imagenes[i][j], ((i*TAM)+j));
            }

        blanco = new Point(TAM-1, TAM-1); 
        
        try{
            error = getAudioClip(new URL(getCodeBase(), "Tercera/Ejercicio04/botonesysonidos/sonidos/error.wav"));
            acierto = getAudioClip(new URL(getCodeBase(), "Tercera/Ejercicio04/botonesysonidos/sonidos/correct.wav"));
            exito = getAudioClip(new URL(getCodeBase(), "Tercera/Ejercicio04/botonesysonidos/sonidos/exito.wav"));
        }catch(MalformedURLException e){};
        
        boton();
        
        this.setSize(240, 262);
    }

    private void boton() throws HeadlessException {
        this.setLayout(new BorderLayout());
        start = new Button("Empezar");
        this.add("South", start);
    }
    
    public void update(Graphics g) {
        paint(g);
    }
    
    public void paint(Graphics g){
        noseve.setColor(Color.red);
        noseve.fillRect(0, 0, 240, 300);
        
        for (int i=0; i < TAM; i++)
            for (int j=0; j < TAM; j++){
                lugares[i][j].paint(noseve, this, lugares[i][j].DIM*j, lugares[i][j].DIM*i);
            }
        
        //noseve.drawImage(imagenes[0][0], 0, 0, 50, 50, this);
        
        g.drawImage(imagen, 0, 0, this);
    }
    
    public boolean mouseDown(Event ev, int x, int y){
        Point click;
        click = new Point(y/Lugar.DIM, x/Lugar.DIM);
        if(!mover(click)) error.play();
        else acierto.play();
        return true;
    }

    public boolean mover(Point click) {
        Point desplazamiento, hasta;
        
        desplazamiento = new Point(delta(click.x, blanco.x), delta(click.y, blanco.y));
        if (desplazamiento.x == 0 && desplazamiento.y == 0) return false;
        if (desplazamiento.x != 0 && desplazamiento.y != 0) return false;
        
        hasta = new Point(click.x + desplazamiento.x, click.y + desplazamiento.y);
        if (!((blanco.x == hasta.x) && (blanco.y == hasta.y)))
            mover(hasta);
        lugares[blanco.x][blanco.y].setImagen(lugares[click.x][click.y].getImagen());
        lugares[blanco.x][blanco.y].valor = lugares[click.x][click.y].valor;
        lugares[click.x][click.y].setImagen(null);
        lugares[click.x][click.y].valor = 24;
        blanco = click;
        
        return true;
    }
    
    public int delta(int a, int b){
        if(a == b) return 0;
        else return ((b-a)/Math.abs(b-a));
    }
    
    public void remover(){
        for(int i=0; i < 100; i++){
            Point fimo = new Point((int)(Math.random()*5), (int)(Math.random()*5));
            mover(fimo);
        }
    }
    
    public boolean action(Event ev, Object obj){
        if(ev.target instanceof Button){
            remover();
            repaint();
        }
        return true;
    }
}