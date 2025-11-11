/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provaracas;

/**
 *
 * @author isama
 */
public abstract class Proton extends Raca{
    
    protected int numserie;

    public Proton(int numserie) {
        this.numserie = numserie;
        this.energia = 120;
    }

    //public void setEnergia(int energia) {
        
   // }
    
    
    @Override
    public int getEnergia(){
        //this.energia = 120;
        return energia;
    }
}
