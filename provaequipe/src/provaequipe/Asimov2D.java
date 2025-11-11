/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provaequipe;

/**
 *
 * @author isama
 */
public class Asimov2D extends Soccer2D{
    

    public Asimov2D(String logo, int qtdmax, int qtdatual) {
        super(logo, qtdmax, qtdatual);
    }

    @Override
    public String jogar(Equipe equipe3) { //sempre o contrário ao que é
        this.desemp_padrao++;
        return Equipe.definirVencedor(this, equipe3);
        
    }
}
