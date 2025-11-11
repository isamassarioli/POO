/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provacruzada;

/**
 *
 * @author isama
 */
public class Nobre extends Cruzada{
    
    public int qtdnobre;
    
    public Nobre(int qtdSoldados, int qtdnobre) {
        super(qtdSoldados);
        this.qtdnobre = qtdnobre;
        //this.forca = forca+(qtdnobre*10); //isso não pode estar aqui
        //this.lema =  //isso eu coloco no lema()
    }

    @Override
    public int getForca() {
        return this.qtdnobre*20 + ((this.getQtdSoldados()-this.qtdnobre)*10);
    }

    @Override
    public String lema() {
        //return lema; o que eu fiz errado
        return "Cruzada forte tem de ter nobres";
        
    }
    
    
    
    
    
}
