/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provacruzada;

/**
 *
 * @author isama
 */
public class Popular extends Cruzada{
    
    protected int mulheres, velhos, crianças;

    public Popular(int qtdSoldados, int mulheres, int velhos, int crianças) {
        super(qtdSoldados);
        this.mulheres = mulheres;
        this.velhos = velhos;
        this.crianças = crianças;
        //this.lema = "Viver é preciso, mas faltam recursos";
        //this.forca = (forca + velhos*2 + mulheres*3 + crianças*1);
    }

    @Override
    public int getForca() {
        return super.getForca() + this.mulheres*3 + this.velhos*2 + this.crianças;
    }

    @Override
    public String lema() {
        return "Viver é preciso, mas faltam recursos";
    }
    
    
    
    

    
    
    
     
     
    
}
