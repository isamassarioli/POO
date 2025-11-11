/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provaequipe;

/**
 *
 * @author isama
 */
public class Mexico extends SEK{
    
    public Mexico(int qtdrobos, int qtdmax, int qtdatual) {
        super(qtdrobos, qtdmax, qtdatual);
        this.desemp_padrao += 5;
        
    }
    
    public String jogar(Equipe equipe2){
        super.jogar(equipe2);
        desemp_padrao--;
        return "";
        
    }
    
    
    
    
    
    
    
}
