/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provacarro;

/**
 *
 * @author isama
 */
public class Tesla extends D {
    
    protected final double preco;

    public Tesla(double aceleracao, double velmax, double dirigibilidade, double propulsao) {
        super(aceleracao, velmax, dirigibilidade, propulsao);
        //Tesla tem preço 60000;
        this.preco = 60000;
    }

    public double getPreco() {
        return preco;
    }
    
    

    

    
    
}
