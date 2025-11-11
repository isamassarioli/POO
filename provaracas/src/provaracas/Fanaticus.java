/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provaracas;

/**
 *
 * @author isama
 */
public class Fanaticus extends Proton{
    

    public Fanaticus(int numserie) {
        super(numserie);
    }
    
    @Override
    public void atacar(Raca guerreiroAtacado, int distancia) {
        if (distancia == Raca.PERTO){
            guerreiroAtacado.energia -= 40;
        }
        else{
            guerreiroAtacado.energia -= 0;
        }
    }
    
    
}
