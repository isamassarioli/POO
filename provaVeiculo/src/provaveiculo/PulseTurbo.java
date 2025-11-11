/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provaveiculo;

/**
 *
 * @author isama
 */
public class PulseTurbo extends Carro{
    
    protected int qtportas;

    public PulseTurbo(int qtportas,String fabricante, int anofabricacao, int anomodelo, int cilindradas) {
        super(fabricante, anofabricacao, anomodelo, cilindradas, "Vermelho" , "Branco");
        this.qtportas = qtportas;
    }

    @Override
    public int getPotencia() {
        return super.getPotencia(); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }

    @Override
    public int getQtrodas() {
        return super.getQtrodas(); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }

    @Override
    public int getCilindradas() {
        return super.getCilindradas(); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }

    @Override
    public int getAnomodelo() {
        return super.getAnomodelo(); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }

    @Override
    public int getAnofabricacao() {
        return super.getAnofabricacao(); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }

    @Override
    public String getFabricante() {
        return super.getFabricante(); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }

    @Override
    int getAno_modelo() {
        return super.getAno_modelo(); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }

    @Override
    public int getAno_fabricacao() {
        return super.getAno_fabricacao(); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }
    
    
    
    
    
}
