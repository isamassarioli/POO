/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provaveiculo;

/**
 *
 * @author isama
 */
public abstract class Carro extends Veiculo{
    
    protected int n_portas;
    protected String corcarroceria;
    protected String corteto;
    
    public Carro(String fabricante, int anofabricacao, int anomodelo, int cilindradas, String corcarroceria, String corteto) {
        super(fabricante, anofabricacao, anomodelo, cilindradas);
        this.n_portas = 5;
        this.qtrodas = 4;
        this.corcarroceria = corcarroceria;
        this.corteto = corteto;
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
        return cilindradas * n_portas/4;
    }
    
    
    
}
