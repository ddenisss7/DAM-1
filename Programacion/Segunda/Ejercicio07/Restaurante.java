/*
Aplicacion para realizar el pedido en un restaurante
 */
package Segunda.Ejercicio07;

import java.awt.Choice;
import java.awt.Event;
import java.awt.Frame;
import java.awt.Label;
import java.awt.List;
import java.awt.TextField;


public class Restaurante extends Frame{
    String comidas[] = {"Desayuno", "Almuerzo", "Cena"};
    String platos[][] = {{"Leche", "Café", "Huevos", "Tostadas", "Mermelada", "Bacon"},
                        {"Paella", "Sopa", "Macarrones", "Ensalada", "Filete", "Pescado", "Hamburguesa"},
                        {"Tortilla", "Sopa", "Pollo", "Bocadillo", "Sandwich"}};
    TextField texto;
    Choice chComida;
    List[] listasPlatos;
    List presentar;
    
    public static void main(String[] args){
        Restaurante app = new Restaurante();
        
    }
    
    public Restaurante(){
        super("Restaurante Salesiano");
        
        setup();
        
        this.pack();
        this.setSize(275, 175);
        this.setVisible(true);
    }
    
    public void setup(){
        this.add("North", new Label("Elige tu comando", Label.CENTER));
        this.chComida = new Choice();
        for(int i = 0; i<comidas.length; i++)
            chComida.add(comidas[i]);
        this.add(chComida);
        listasPlatos = new List[comidas.length];
        for(int i = 0; i<comidas.length; i++){
            listasPlatos[i] = new List(5, true);//nº filas que quiero que se vean, booleano de seleccion multiple
            for(int j=0; j < platos[i].length; j++)
                listasPlatos[i].add(platos[i][j]);
        }
        presentar = listasPlatos[0];
        this.add("East", presentar);
        texto = new TextField("", 40);
        this.add("South", texto);
            
    }
    
      public boolean handleEvent(Event ev){
        if(ev.id == Event.WINDOW_DESTROY){
            System.exit(0);
            return true;
        } else if(ev.id == Event.ACTION_EVENT){
            if(ev.target instanceof Choice){
                this.remove(presentar);
                presentar = listasPlatos[chComida.getSelectedIndex()];
                this.add("East", presentar);
                this.setVisible(true);
                texto.setText(chComida.getSelectedItem() + ":");
            }
           
                
            }  else if((ev.id == Event.LIST_SELECT) || (ev.id == Event.LIST_DESELECT)){
                String frase = chComida.getSelectedItem() + ": ";
                String elecciones[] = presentar.getSelectedItems();
                for(int i=0; i<elecciones.length; i++)
                    frase = frase.concat(" ").concat(elecciones[i]);
                texto.setText(frase);
        }
        return false;
        
    }
}
