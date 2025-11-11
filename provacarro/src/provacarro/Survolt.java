/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provacarro;

/**
 *
 * @author isama
 */
public class Survolt extends B {
    
    protected final double preco;

    public Survolt(double aceleracao, double velmax, double dirigibilidade, double propulsao) {
        super(aceleracao, velmax, dirigibilidade, propulsao);
        //Survolt tem preço 150000;
        this.preco = 150000;
    }

    @Override
    public double getPreco() {
        return preco;
    }
    
    
    
    
    
    
}
