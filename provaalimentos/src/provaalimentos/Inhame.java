/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provaalimentos;

/**
 *
 * @author isama
 */
public class Inhame extends Legume{
    
    protected String nome = "Inhame";
    
    public Inhame(double peso, String validade) {
        super(peso, validade);
    }

    
    @Override
    public String getNutrientes(){
        return "Ferro, Proteína e Fibras";
    }
    
    @Override
    public String getNome(){
        return nome;
    }
    
    
    
    


}
