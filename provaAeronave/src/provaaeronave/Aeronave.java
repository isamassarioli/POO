/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provaaeronave;

/**
 *
 * @author isama
 */
public abstract class Aeronave {
    
    protected String fabricante;
    protected int anofabricacao;
    protected int anomodelo;
    protected int capcarga;
    protected int qtmisseis;

    public Aeronave(String fabricante, int anofabricacao, int anomodelo, int capcarga, int qtmisseis) {
        this.fabricante = fabricante;
        this.anofabricacao = anofabricacao;
        this.anomodelo = anomodelo;
        this.capcarga = capcarga;
        this.qtmisseis = qtmisseis;
    }

    public String getFabricante() {
        return fabricante;
    }

    public int getAnoFabricacao() {
        return anofabricacao;
    }

    public int getAnoModelo() {
        return anomodelo;
    }

    public int getCapacidadeCarga() {
        return capcarga;
    }

    public int getQuantidadeMisseis() {
        return qtmisseis;
    }

    public abstract double getCapacidadeAtaque();

   
   



    
    
    
    
    
}
