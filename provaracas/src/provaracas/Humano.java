/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provaracas;

/**
 *
 * @author isama
 */
public abstract class Humano extends Raca{
    
    protected String nome;
    protected String unidade;

    public Humano(String nome, String unidade) {
        this.nome = nome;
        this.unidade = unidade;
    }

    @Override
    public int getEnergia() {
        return energia;
    }
    
    
    
    
    
}
