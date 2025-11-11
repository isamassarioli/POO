/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provacruzada;

/**
 *
 * @author isama
 */
public abstract class Cruzada {
    
    protected int qtdSoldados;
    //protected int forca; // isso não pode estar aqui
    protected static int Qt_Cruzada;
    //protected String lema; //isso não pode estar aqui

    public Cruzada(int qtdSoldados) {
        this.qtdSoldados = qtdSoldados;
        //this.forca = qtdSoldados*10; //isso não pode estar aqui
        Qt_Cruzada++;
    }

    public static int getQt_Cruzada() {
        return Qt_Cruzada;
    }

    public int getQtdSoldados() {
        return qtdSoldados;
    }
    
    public abstract String lema();

    public int getForca() {
        return (this.qtdSoldados*10);//aqui deveria fazer o cálculo da força
    }  
}
