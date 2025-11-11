/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provaequipe;

/**
 *
 * @author isama
 */
public abstract class Soccer2D extends Equipe{
    
    //private static int qtdsoccer;
    private String logo;
    
    public Soccer2D(String logo, int qtdmax, int qtdatual) {
        //qtdsoccer++;
        super(qtdmax, qtdatual);
        this.logo = logo;
        
    }
    
    
    
    
}
