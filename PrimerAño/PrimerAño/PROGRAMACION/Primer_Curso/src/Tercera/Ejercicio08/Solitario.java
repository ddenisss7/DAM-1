/*
 Debemos cargar las imágenes en memoria ram y luego usar una variable para 
 que apunte a la dirección de memoria de la imágen

 getImage(ruta, nombre del archivo)
 getCodeBase() - devuelve la ruta de donde está tu código base
 */
package Tercera.Ejercicio08;

import java.applet.Applet;
import java.awt.Color;
import java.awt.Event;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Rectangle;
import java.util.ArrayList;

public class Solitario extends Applet {
    public static final int NUMCARTAS = 52;
    public static final int CPP = 13;
    public static final int NUM_PALOS = 4;
    public static final int NUM_JUEGOS = 7;
    Image imagen;
    Graphics noseve;
    Image imagenes[];
    Image reverso;
    Baraja baraja;
    Rectangle rectangulo;
    MazoSecundario mazoSecundario;
    Carta activa;
    MazoPalo mazoPalos[];
    MazoJuego mazoJuegos[];
    
    public void init() {
        imagen = this.createImage(840, 700);
        noseve = imagen.getGraphics();
        
        String palos[] = {"_of_clubs.png", "_of_diamonds.png", "_of_hearts.png", "_of_spades.png"};
        
        imagenes = new Image[NUMCARTAS];
        for (int i=0; i < NUMCARTAS; i++){
            imagenes[i] = getImage(getCodeBase(), "Tercera/Ejercicio08/Cartas/" + ((i%CPP)+1) + palos[i/CPP]);
        }
        reverso = getImage(getCodeBase(), "Tercera/Ejercicio08/Cartas/reverso.png");
        
        rectangulo = new Rectangle(5, 5, Carta.ANCHURA, Carta.ALTURA);
        
        baraja = new Baraja(imagenes);
        
        mazoSecundario = new MazoSecundario();
        
        mazoPalos = new MazoPalo[NUM_PALOS];
        for(int i=0; i < NUM_PALOS; i++)
            mazoPalos[i] = new MazoPalo(i* (Carta.ANCHURA + 20) + 365);
        
        mazoJuegos = new MazoJuego[NUM_JUEGOS];
        for(int i=0; i < NUM_JUEGOS; i++)
            mazoJuegos[i] = new MazoJuego(i* (Carta.ANCHURA + 20) + 5);
        
        this.setSize(840, 700);
    }
    
    public void update(Graphics g) {
        paint(g);
    }
    
    public void paint(Graphics g){
        noseve.setColor(Color.GREEN);
        noseve.fillRect(0, 0, 840, 700);
        
        noseve.drawImage(reverso, 5, 5, Carta.ANCHURA, Carta.ALTURA, this);
        
        for(int i=0; i < mazoPalos.length; i++)
            mazoPalos[i].paint(noseve, this); 
        
        for(int i=0; i < mazoJuegos.length; i++)
            mazoJuegos[i].paint(noseve, this); 
        
        mazoSecundario.paint(noseve, this);

        g.drawImage(imagen, 0, 0, this);
    }
    
    public boolean mouseDown(Event ev, int x, int y){
        if(rectangulo.contains(x, y)){
            if(!baraja.getCartas().isEmpty()){
                mazoSecundario.anadir(baraja.sacarCarta());
                mazoSecundario.recolocar();
            }else{
                baraja.setCartas(mazoSecundario.getCartas());
                mazoSecundario.setCartas(new ArrayList<Carta>());
                mazoSecundario.anadir(baraja.sacarCarta());
            }
        }
        
        if(!mazoSecundario.getCartas().isEmpty())
            if(mazoSecundario.extraer().contains(x, y))
                activa = mazoSecundario.extraer();
        
        for(int i=0; i < mazoJuegos.length; i++)
            if(!mazoJuegos[i].getCartas().isEmpty())
                if(mazoJuegos[i].extraer().contains(x, y))
                    activa = mazoJuegos[i].extraer();
        
        repaint();
        
        return true;
    }
    
    public boolean mouseDrag(Event ev, int x, int y){
        if(activa != null){
            activa.update(x-(Carta.ANCHURA/2), y-(Carta.ALTURA/2));
            repaint();
        }
        return true;
    }
    
    public boolean mouseUp(Event ev, int x, int y){
        if(activa != null){
            for(int i=0; i < NUM_PALOS; i++)
                if(activa.intersects(mazoPalos[i]))
                    if(mazoPalos[i].anadir(activa)){
                       if(!mazoSecundario.getCartas().isEmpty()){
                        mazoSecundario.eliminar();
                        break;
                       }
                    } 
            for(int i=0; i < NUM_JUEGOS; i++){
                if(mazoJuegos[i].getCartas().isEmpty()){
                    if(activa.intersects(mazoJuegos[i])){
                        mazoJuegos[i].anadir(activa);
                        mazoSecundario.eliminar();
                        break;
                    }
                }else
                    if(activa.intersects(mazoJuegos[i].extraer()))
                        if(mazoJuegos[i].anadir(activa)){
                            mazoSecundario.eliminar();
                            break;
                        }
            }
            mazoSecundario.recolocar();
            activa = null;
            repaint();
        }
        return true;
    }
}