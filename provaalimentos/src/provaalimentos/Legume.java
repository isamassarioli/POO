/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provaalimentos;

/**
 *
 * @author isama
 */
public abstract class Legume extends Alimento{
    
    private Legume combinado;


    public Legume(double peso, String validade) {
        super(peso, validade);
    }    

    void combinar(Legume l2) {
        this.combinado = l2;
    }

    String getCombinacao() {
        return this.getNome()+ " e " + this.combinado.getNome();
    }

    double getPeso() {
        return peso;
    }

    String getValidade() {
        return validade;
    }
}
