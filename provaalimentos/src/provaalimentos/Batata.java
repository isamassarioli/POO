/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provaalimentos;

/**
 *
 * @author isama
 */
public class Batata extends Legume {
    
    protected String nome = "Batata";

    
    public Batata(double peso, String validade) {
        super(peso, validade);
    }

    @Override
    public String getNutrientes(){
        return "Cálcio, Ferro, Potássio, Fosforo e Carboidratos";
    }
    
    @Override
    public String getNome(){
        return nome;
    }
    
    

    
}
