/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provaequipe;

/**
 *
 * @author isama
 */
public abstract class SEK extends Equipe{
    
    protected int qtdrobos;
    
    public SEK(int qtdrobos, int qtdmax, int qtdatual) {
        super(qtdmax, qtdatual);
        this.qtdrobos = qtdrobos;
        
    }
}
