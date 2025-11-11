/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provadrones;

/**
 *
 * @author isama
 */
public class Mavic extends DroneVoador{
    
    protected double resolucaovisual;
            // Par�metros (nessa ordem): resolu��o visual, numero de s�rie, ano de fabrica��o

    public Mavic(double resolucaovisual, int autonomiavoo, int numserie, int anofabricacao) {
        super(autonomiavoo, numserie, anofabricacao);
        this.resolucaovisual = resolucaovisual;
        
    }

    @Override
    public double getValor() {
        return (super.getValor()+resolucaovisual/10); 
    }

    public double getResolucaoVisual() {
        return resolucaovisual;
    }

    public void setResolucaoVisual(double resolucaovisual) {
        this.resolucaovisual = resolucaovisual;
    }

    @Override
    public int getAutonomiaVoo() {
        return autonomiavoo;
    }

    
    
    
    
    
}
