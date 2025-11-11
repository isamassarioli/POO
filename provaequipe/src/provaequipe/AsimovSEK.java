/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provaequipe;

/**
 *
 * @author isama
 */
public class AsimovSEK extends SEK{

    public AsimovSEK(int qtdrobos, int qtdmax, int qtdatual) {
        super(qtdrobos, qtdmax, qtdatual);
    }
    
    @Override
    public String jogar(Equipe equipe4) {
        super.jogar(equipe4);
        if(qtdrobos == 3){
            desemp_padrao +=3;
        }
        return Equipe.definirVencedor(this, equipe4);
    }
    
    
    
}
