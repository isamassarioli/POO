/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provacarro;

/**
 *
 * @author isama
 */
public abstract class B extends Carro{
    
    private static int QtB = 0;
    
    public B(double aceleracao, double velmax, double dirigibilidade, double propulsao) {
        super(aceleracao, velmax, dirigibilidade, propulsao);
        B.QtB++;
    }
    
    
   
    
    public static int getQtB() {
        return QtB;
    }
    
}
