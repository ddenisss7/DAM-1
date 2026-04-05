package Segunda.Ejercicio05;


import java.awt.Frame; //Importamos desde un paquete awt la funcion Frame.
import java.awt.Button;
import java.awt.Event;
import java.awt.Panel;
import java.awt.Graphics;

public class OvalApp extends Frame{
    Ovalo ovalo;
    
    public static void main(String[] args){
        OvalApp app = new OvalApp();


    }
    public OvalApp(){  // Método constructor (Se llama con NEW) que se llama igual que la clase.
        super("Dibujando óvalos"); // super significa que es el método constructor de la SUPER clase, de la clase Frame.

        ovalo = new Ovalo();

        Button boton1 = new Button("Siguiente");
        Button boton2 = new Button("Salir");

        Panel panel = new Panel();
        panel.add(boton1);
        panel.add(boton2);
        this.getGraphics();
        
        this.add("South", panel);  //this es el objeto de frame. La distribucion de una ventana "frame" LAYOUT se divide en 5 partes.
       
        this.pack();

        this.setSize(300,300); //get para coger y set para modificar.
        this.setVisible(true);
    }

    public void paint(Graphics g){
        ovalo.dibujar(g);
    }
    public boolean handleEvent (Event ev){ //evento mas general "handleEvent"
        if(ev.id == Event.WINDOW_DESTROY){
            System.exit(0);
            return true;
        }else if(ev.id == Event.ACTION_EVENT)
            if(ev.target instanceof Button){ ///instanceof para comparar dos clases (para ver si el objeto que generó el evento es un botón)
                if(ev.arg.equals("Salir")){ //arg es el texto del botón, esta comparación es para ver si es el botón salir
                    System.exit(0);
                    return true;
                }
                if(ev.arg.equals("Siguiente"))
                    ovalo.inicializar();
                    this.repaint();
                    return true;
            }
            {
        }
        
        return false;
    }
}

