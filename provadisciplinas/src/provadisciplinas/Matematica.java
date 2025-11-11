/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provadisciplinas;

/**
 *
 * @author isama
 */
public class Matematica extends Exatas{
    
    public Matematica(String ementa, String cprogramatico) {
        super(ementa, cprogramatico);
        this.lema = "No meu universo tudo é exato"; 
        this.nome = "Matemática";
        
    }
    
    @Override
    public String getNome(){
        return nome;
    }
    
    public Matematica(){
       super("Numeros", "123 456"); //chamar direto, sem this
       this.lema = "No meu universo tudo é exato"; 
    }
    
    @Override
    public String getEmenta() {
        return ementa;
    }

    @Override
    public String getCprogramatico() {
        return cprogramatico;
    }

    @Override
    public String getLema() {
        return lema;
    }

    
 
    
}
