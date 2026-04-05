/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Tercera.Ejercicio08;

public class MazoPalo extends Mazo{
    public static final int POSY = 5;
    int palo;
    
    public MazoPalo(int pX){
        super(pX, POSY, Carta.ANCHURA, Carta.ALTURA);
    }
    
    public boolean anadir(Carta carta){
        if(cartas.isEmpty() && carta.getValor() == 1){
            cartas.add(carta);
            palo = carta.getPalo();
            recolocar();
            return true;
        }else{
            if((palo == (carta.getPalo()) && (carta.getValor()-1 == extraer().getValor()))){
                cartas.add(carta);
                recolocar();
                return true;
            }
        }
        return false;
    }
    
    public void recolocar(){
        this.extraer().update(x, POSY);
    }
    
}
