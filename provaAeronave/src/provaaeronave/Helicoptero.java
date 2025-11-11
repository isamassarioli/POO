/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provaaeronave;

/**
 *
 * @author isama
 */
public class Helicoptero extends Aeronave{
    
    protected int qthelices;
    protected int potenciamotor;

    public Helicoptero(String fabricante, int anofabricacao, int anomodelo, int capcarga, int qtmisseis) {
        super(fabricante, anofabricacao, anomodelo, capcarga, qtmisseis);
    }

    public int getPotenciaMotor() {
       return potenciamotor;
    }

    public int getQuantidadeHelices() {
        return qthelices; 
    }

    @Override
    public double getCapacidadeAtaque() {
       return ((qthelices * potenciamotor * 2) / qtmisseis);
    }
    

    
    
}
