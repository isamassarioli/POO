/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provacarro;

/**
 *
 * @author isama
 */
public abstract class D extends Carro{
    
    private static int QtD = 0;
    
    public D(double aceleracao, double velmax, double dirigibilidade, double propulsao) {
        super(aceleracao, velmax, dirigibilidade, propulsao);
        D.QtD++;
    }
        
    static int getQtD() {
        return QtD;
    }

    
}
