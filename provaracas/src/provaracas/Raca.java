/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provaracas;

/**
 *
 * @author isama
 */
public abstract class Raca {
    
    protected int energia;
    public static final int PERTO = 0;
    public static final int MEDIO = 1;
    public static final int LONGE = 2;

    public Raca() {
        this.energia = 100;
    }
    
    public abstract void atacar(Raca guerreiroAtacado, int distancia);

    public int getEnergia() {
        return energia;
    }
    
    
   
    
    
    
}
