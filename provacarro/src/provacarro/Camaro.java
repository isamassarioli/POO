/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provacarro;

/**
 *
 * @author isama
 */
public class Camaro extends C {

    protected final double preco;
    
    public Camaro(double aceleracao, double velmax, double dirigibilidade, double propulsao) {
        super(aceleracao, velmax, dirigibilidade, propulsao);
        //Camaro tem preço 110000;
        this.preco = 110000;
    }    
   
    
    
    @Override
    public double getPreco() {
        return preco;
    }
    
    
    
    

    

    

    
    
}
