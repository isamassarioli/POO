/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provaracas;

/**
 *
 * @author isama
 */
public class Tanque extends Humano{
    
    protected static int quantidade;
    

    public static int getQt() {    
        return quantidade;
    }
    
    public Tanque(String nome, String unidade) {
        super(nome, unidade);
        quantidade++;
    }

    @Override
    public void atacar(Raca guerreiroAtacado, int distancia) {
        guerreiroAtacado.energia -= 30;
    }
}
