/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provaaeronave;

/**
 *
 * @author isama
 */
public class Gripen extends Caca{
    // Todo Gripen possui fabricante, ano de fabricação, ano do modelo, capacidade de carga e avionica (nessa ordem)
    

    public Gripen(String fabricante, int anofabricacao, int anomodelo, int capcarga, int avionica) {
        super(fabricante, anofabricacao, anomodelo, capcarga, 6, avionica);
    }

    @Override
    public double getCapacidadeAtaque() {
        return super.getCapacidadeAtaque()*1.5; 
    }
    
    

    
}
