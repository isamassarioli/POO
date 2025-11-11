/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provaaeronave;

/**
 *
 * @author isama
 */
public class Caca extends Aeronave{
    protected int avionica;
    // Caças possuem fabricante, ano de fabricação, ano do modelo, capacidade de carga, quantidade de misseis e avionica

    public Caca(String fabricante, int anofabricacao, int anomodelo, int capcarga, int qtmisseis, int avionica) {
        super(fabricante, anofabricacao, anomodelo, capcarga, qtmisseis);
        this.avionica = avionica;
        
    }

    public Caca(String fabricante, int anofabricacao, int anomodelo, int capcarga) {
        super(fabricante, anofabricacao, anomodelo, capcarga, 4);
        this.avionica = 3;
    }

    @Override
    public double getCapacidadeAtaque() {
        return (capcarga * avionica) / qtmisseis;
    }
    
    public int getAvionica() {
       return avionica;
    }


    
    
    

    
    
    

    
}
