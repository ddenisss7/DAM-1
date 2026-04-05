package Tercera.Ejercicio2;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;

public class Obstaculo{
    
    public static final int ANCHURA = 15;
    public static final int POSINICIAL = 300;
    public static final int VELX = -2; // Velocidad de la tuberia 
    Rectangle rect1;
    
    public Obstaculo() {
        //Calculamos una altura que el dinosaurio pueda saltar (entre 20 y 60 px)
        int altura = (int)(Math.random() * 20) + 20;
        
        //Calculamos la posición Y para que el obstáculo nazca pegado al suelo (Y=300)
        int posY = 300 - altura;
        
        //Creamos el rectángulo con la nueva Y calculada
        rect1 = new Rectangle(POSINICIAL, posY, ANCHURA, altura);
    }
    
    public void paint(Graphics gg){
        gg.setColor(Color.GREEN);
        gg.fillRect(rect1.x, rect1.y, rect1.width, rect1.height);
    }
    
    public void update(){
        rect1.x += VELX;
    }
}