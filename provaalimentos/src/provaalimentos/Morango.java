/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provaalimentos;

/**
 *
 * @author isama
 */
public class Morango extends Fruta {
    
    protected String nome = "Morango";

    public Morango(double peso, String validade) {
        super(peso, validade);
    }
    

    @Override
    public String getNutrientes(){
        return "Potássio e Vitamina A";
    }
    
    @Override
    public String getNome(){
        return nome;
    }
    
    

    
}
