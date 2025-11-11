/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provaveiculo;

/**
 *
 * @author isama
 */
public class Moto extends Veiculo{
    
    protected String cor;
    
    public Moto(String cor, String fabricante, String custom, int anofabricacao, int anomodelo, int cilindradas, int qtrodas) {
        super(fabricante, anofabricacao, anomodelo, cilindradas);
        this.cor = cor;
        this.qtrodas = qtrodas;
        
    }
    public Moto(String fabricante, String custom, int anofabricacao, int anomodelo, int cilindradas, int qtrodas) {
        super(fabricante, anofabricacao, anomodelo, cilindradas);
        this.qtrodas = qtrodas;
        this.cor = "Incolor";
        
    }
    

    public String getCor() {
        return cor;  
    }

    @Override
    public String getFabricante() {
        return fabricante;
    }

    @Override
    public int getAnofabricacao() {
        return anofabricacao;
    }

    @Override
    public int getAnomodelo() {
        return anomodelo;
    }

    @Override
    public int getCilindradas() {
        return cilindradas;
    }

    @Override
    public int getQtrodas() {
        return qtrodas;
    }

    @Override
    public int getPotencia() {
        return cilindradas/qtrodas;
    }
    
    
    
}
