/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provaracas;

/**
 *
 * @author isama
 */
public abstract class Zerg extends Raca{
    
    protected String colonia;

    public Zerg(String colonia) {
        this.colonia = colonia;
        this.energia = 90;
    } 

    //public void setEnergia(int energia) {
        
    //}
    
    @Override
    public int getEnergia(){
        //this.energia = 90;
        return energia;
        
    }
}
