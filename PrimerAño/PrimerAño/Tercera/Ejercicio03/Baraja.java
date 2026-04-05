/*

 */
package Tercera.Ejercicio03;

import java.awt.Image;
import java.util.ArrayList;
import java.util.Collections;

public class Baraja {
    ArrayList<Carta> cartas;
    
    public Baraja(Image imagenes[]){
        cartas = new ArrayList<Carta>();
        
        for (int i=0; i < BlackJack.NUMCARTAS; i++)
            cartas.add(new Carta(imagenes[i], ((i%BlackJack.CPP)+1)));
        
        Collections.shuffle(cartas);  //desordenar los elementos de la lista
    }
    
    public Carta sacarCarta(){
        Carta actual = cartas.get(0);
        cartas.remove(0);
        return actual;
    }
}
