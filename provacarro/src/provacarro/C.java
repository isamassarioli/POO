/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provacarro;

/**
 *
 * @author isama
 */
public abstract class C extends Carro{
    
    private static int QtC = 0;

    public C(double aceleracao, double velmax, double dirigibilidade, double propulsao) {
        super(aceleracao, velmax, dirigibilidade, propulsao);
        C.QtC++;
    }

    public static int getQtC() { 
        return QtC;
    }

    
    
}
