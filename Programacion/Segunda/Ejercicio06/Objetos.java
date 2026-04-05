/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Segunda.Ejercicio06;

import java.awt.Button;
import java.awt.Canvas;
import java.awt.Choice;
import java.awt.Color;
import java.awt.Event;
import java.awt.Frame;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.awt.Label;
import java.awt.Panel;
import java.awt.TextArea;
import java.awt.TextField;

public class Objetos extends Frame{
    TextArea textArea;
            
    public static void main(String[] args){
        Objetos app = new Objetos();
    }
    
    public Objetos() {
    super("Trabajando con objetos en java");
    
        setup();
    
    this.pack();
    this.setSize(400, 400);
    this.setVisible(true);
    }

    public void setup(){
        Panel principal = new Panel();
        principal.setLayout(new GridLayout(3, 3));
        Panel paneles[][] = new Panel[3][3];
        for(int i = 0; i < 3; i++)
            for(int j=0; j < 3; j++)
                paneles[i][j] = new Panel();
        
        paneles[0][0].add(new Label("Campo de texto"));
        paneles[0][0].add(new MiTextField("", 15));
        
        
        textArea = new TextArea(5, 10);
        textArea.setBackground(Color.yellow);
        paneles[0][1].add(textArea);
        
        paneles[0][2].add(new MiBoton("Borrar", textArea));
        
        String opciones[] = {"Si", "No", "Quizas"};
        paneles[1][0].add(new MiChoice(opciones, textArea));
        
        paneles[1][1].add(new MiCanvas());
        
        
        principal.add(paneles[0][0]);
        principal.add(paneles[0][1]);
        principal.add(paneles[0][2]);
        principal.add(paneles[1][0]);
        principal.add(paneles[1][1]);
        
        this.add("Center", principal);
    }
    
    public boolean handleEvent(Event ev){
        if(ev.id == Event.WINDOW_DESTROY){
            System.exit(0);
            return true;
        }
        return false;
        
    }
}

class MiTextField extends TextField{

    public MiTextField(String string, int i){
        super(string, i);
    }
    
    
    public boolean action(Event ev, Object obj){
        String texto = this.getText();
        this.setText(texto.toUpperCase());
        return true;
    }

}

class MiBoton extends Button{
    TextArea texto;
    MiBoton(String string, TextArea texto){
        super(string);
        this.texto = texto;
    }
    public boolean action(Event ev, Object obj){
        texto.setText(" ");
        return true;
    }
}

class MiChoice extends Choice{

    private final TextArea textArea;

    public MiChoice(String ops[], TextArea textArea){
        super();
        for(int i = 0; i < ops.length; i++)
            this.add(ops[i]);
        this.textArea = textArea;
    }
    
    public boolean action(Event ev, Object ob){
        String texto = this.getSelectedItem();
        textArea.setText(texto.toUpperCase());
        return true;
    }
    
}

class MiCanvas extends Canvas{
    int posX, posY;

    public MiCanvas() {
        super();
        this.setSize(75, 75);
        this.setBackground(Color.yellow);
        setForeground(Color.red);
        this.setVisible(true);
    } 
    
    public void paint(Graphics g){
        g.fillRect(posX, posY, 5, 5);
    }
    
    public boolean mouseDown(Event ev, int x, int y){
        posX = x;
        posY = y;
        repaint();
        
        return true;
    }
        
    
    
}