/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provaalimentos;

/**
 *
 * @author isama
 */
public class Uva extends Fruta {
    
    protected String nome = "Uva";
    
    public Uva(double peso, String validade) {
        super(peso, validade);
    }
   
    @Override
    public String getNutrientes(){
        return "Cobre e Vitamina K";
    }
    
    @Override
    public String getNome(){
        return nome;
    }
    
    
}
