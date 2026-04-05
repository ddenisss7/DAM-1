/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Tercera.Ejercicio2;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;


public class Dinosaurio extends Rectangle {
    public static final int TOPE = 170;
    int velY = -5;
    private boolean salto = false;
    public Dinosaurio(){
        super(20, 250, 20, 50);
    }

    public boolean isSalto() { //get para privadosn (encapsulados)
        return salto;
    }

    public void setSalto(boolean salto) {
        this.salto = salto;
    }
    
     public void paint(Graphics g){ 
        g.setColor(Color.yellow); 
        g.fillRect(x, y, width, height); 
    }
     
    public void update(){
        if(salto){
            y += velY;
            if(y <= TOPE)
                velY = -velY;
            if(y >= 250){
                velY = -velY;
                setSalto(false);
            }
            
        }
    }
    
     
    public boolean colision(Obstaculo obstaculos){
        if(this.intersects(obstaculos.rect1)){
             return true;
        } 
        return false;
        
    }
    
}
