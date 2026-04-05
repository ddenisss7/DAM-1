/*
 Debemos cargar las imágenes en memoria ram y luego usar una variable para 
 que apunte a la dirección de memoria de la imágen

 getImage(ruta, nombre del archivo)
 getCodeBase() - devuelve la ruta de donde está tu código base
 */
package Tercera.Ejercicio03;

import java.applet.Applet;
import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.Color;
import java.awt.Event;
import java.awt.Graphics;
import java.awt.HeadlessException;
import java.awt.Image;
import java.awt.Label;
import java.awt.Panel;
import java.awt.Rectangle;
import java.awt.TextField;

public class BlackJack extends Applet {
    public static final int NUMCARTAS = 52;
    public static final int CPP = 13;
    
    Image imagen;
    Graphics noseve;
    Image imagenes[];
    Mano jugador, crouppier;
    Baraja baraja;
    TextField apuesta;
    Button carta, planto;
    
    public void init() {
        imagen = this.createImage(700, 500);
        noseve = imagen.getGraphics();
        String palos[] = {"_of_clubs.png", "_of_diamonds.png", "_of_hearts.png", "_of_spades.png"};
        imagenes = new Image[NUMCARTAS];
        
        for (int i=0; i < NUMCARTAS; i++){
            imagenes[i] = getImage(getCodeBase(), "Tercera/Ejercicio03/Cartas/" + ((i%CPP)+1) + palos[i/CPP]);
            /*try{
                cartas[i] = new Carta(imagenes[i], ((i%CPP)+1));
            }catch(NullPointerException e){}*/
        }    
        
        baraja = new Baraja(imagenes);    
        
        jugador = new Mano(290);
        crouppier = new Mano(60);
 
        confPaneles();

        this.setSize(700, 500);
    }

    private void confPaneles() throws HeadlessException {
        this.setLayout(new BorderLayout());
        
        Panel primerPanel = new Panel();
        primerPanel.setBackground(Color.GREEN);
        Label etiqueta = new Label("Introduc tu apuesta: ", Label.RIGHT);
        apuesta = new TextField("", 10);
        primerPanel.add(etiqueta);
        primerPanel.add(apuesta);
        this.add("North", primerPanel);
        
        Panel segundoPanel = new Panel();
        segundoPanel.setBackground(Color.GREEN);
        carta = new Button("¡Carta!");
        planto = new Button("¡Me planto!");
        segundoPanel.add(carta);
        segundoPanel.add(planto);
        this.add("South", segundoPanel);
    }
    
    public void update(Graphics g) {
        paint(g);
    }
    
    public void paint(Graphics g){
        noseve.setColor(Color.GREEN);
        noseve.fillRect(0, 0, 700, 500);
        
        jugador.paint(noseve, this);
        crouppier.paint(noseve, this);
        
        g.drawImage(imagen, 0, 0, this);
    }
    
    public boolean action(Event ev, Object obj){
        if(ev.target instanceof TextField){
            apuesta.setEditable(false);
            crouppier.recibirCarta(baraja.sacarCarta());
            jugador.recibirCarta(baraja.sacarCarta());
            jugador.recibirCarta(baraja.sacarCarta());
            repaint();
            return true;
        }else if(ev.target instanceof Button){
            if(ev.arg.equals("¡Carta!")){
                jugador.recibirCarta(baraja.sacarCarta());
                repaint();
                if(jugador.seHaPasado())
                    juegaElCrouppier();
                return true;  
            }else if(ev.arg.equals("¡Me planto!")){
                juegaElCrouppier();
                return true;
            }
        }
        return true;
    }
    
    public void juegaElCrouppier(){
        while (crouppier.menor17())
            crouppier.recibirCarta(baraja.sacarCarta());
        repaint(); 
    }
}