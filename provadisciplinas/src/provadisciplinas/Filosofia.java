/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provadisciplinas;

/**
 *
 * @author isama
 */
public class Filosofia extends Humanas{
    
    public Filosofia(String ementa, String cprogramatico) {
        super(ementa, cprogramatico); 
        this.lema = "Penso, logo existo";  
        this.nome = "Filosofia";
    }
    
    @Override
    public String getNome(){
        return nome;
    }
    
    @Override
    public String getEmenta() {
        return ementa;
    }

    @Override
    public String getCprogramatico() {
        return cprogramatico;
    }
}
