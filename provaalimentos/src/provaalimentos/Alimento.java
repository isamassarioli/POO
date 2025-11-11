/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provaalimentos;

/**
 *
 * @author isama
 */
abstract class Alimento {
    
    private static int quantidade = 0;
    private String nome;
    private String nutrientes;
    protected double peso;
    protected String validade;

    public Alimento(double peso, String validade) {
        this.peso = peso;
        this.validade = validade;
        Alimento.quantidade++;
    }

    public static int getQuantidade() {
        return quantidade;    
    }

    public String getNome() {
        return nome; 
    }

    public String getNutrientes() {
        return nutrientes;
    }
    
}
