/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package provaequipe;

/**
 *
 * @author isama
 */
public abstract class Equipe {
    private int qtdmax;
    private int qtdatual;
    protected double desemp_padrao;
    private int partidas;
    private int qtPartidasDisputadas;

    public Equipe(int qtdmax, int qtdatual) {
        this.qtdmax = qtdmax;
        this.qtdatual = qtdatual;
        this.desemp_padrao = 1;
        this.partidas = 0;
    }
    
    private double getDesempenho() {
        return desemp_padrao;
    }
    
    public String jogar(Equipe equipe2){
        this.qtPartidasDisputadas++;
        equipe2.qtPartidasDisputadas++;
        return "";
    }
    
    protected static String definirVencedor(Equipe equipe1, Equipe equipe2) {
        double valorEQuipe1 = Math.random();
        double valorEquipe2 = Math.random();
        if ((valorEQuipe1 * equipe1.getDesempenho()) > valorEquipe2 * equipe2.getDesempenho()) {
            return equipe1.getClass().getSimpleName() + " VENCEU " + equipe2.getClass().getSimpleName();
        } else {
            return equipe1.getClass().getSimpleName() + " PERDEU para " + equipe2.getClass().getSimpleName();
        }

    }

    
    
    
}
