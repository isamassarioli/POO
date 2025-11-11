/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provaveiculo;

/**
 *
 * @author isama
 */
public abstract class Veiculo {
    
    protected String fabricante;
    protected int anofabricacao;
    protected int anomodelo;
    protected int cilindradas;
    protected int qtrodas;
    protected int potencia;

    public Veiculo(String fabricante, int anofabricacao, int anomodelo, int cilindradas) {
        this.fabricante = fabricante;
        this.anofabricacao = anofabricacao;
        this.anomodelo = anomodelo;
        this.cilindradas = cilindradas;
    }

    public int getPotencia() {
        return potencia;
    }

    public int getAno_fabricacao() {
        return anofabricacao;
    }

    int getAno_modelo() {
        return anomodelo;
    }

    public String getFabricante() {
        return fabricante;
    }

    public int getAnofabricacao() {
        return anofabricacao;
    }

    public int getAnomodelo() {
        return anomodelo;
    }

    public int getCilindradas() {
        return cilindradas;
    }

    public int getQtrodas() {
        return qtrodas;
    }
    
    
    
    

    
    
    
    
}
