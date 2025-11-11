/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provadrones;

/**
 *
 * @author isama
 */
public class DroneVoador extends Drone{
    
    protected final int autonomiavoo;
    
    public DroneVoador(int autonomiavoo, int numserie, int anofabricacao) {
        super(numserie, anofabricacao);
        this.autonomiavoo = autonomiavoo;
    }

    @Override
    public double getValor() {
        double valor = this.autonomiavoo * this.getNumserie();
        valor = valor / this.getAnofabricacao();
        return valor;
    }

    public int getAutonomiaVoo() {
        return autonomiavoo;
    }

    
    
}
