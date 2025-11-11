/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provaracas;

/**
 *
 * @author isama
 */
public class Barata extends Zerg{

    public Barata(String colonia) {
        super(colonia);
    }
    
     
    
    public void entocar(){
        this.energia += 5; 
    }

    @Override
    public void atacar(Raca guerreiroAtacado, int distancia) {
        switch (distancia) {
            case Raca.PERTO -> guerreiroAtacado.energia -= 25;
            case Raca.MEDIO -> guerreiroAtacado.energia -= 20;
            default -> guerreiroAtacado.energia -= 0;
        }
    }
    
}
