/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provaoni;

/**
 *
 * @author isama
 */
public abstract class Oni {

    protected static int quantidade;
    protected final String nome; //usando final, ele é imutavel
    protected int poder;
    protected int energia;
    protected int ataque;

    public Oni(String nome) {
        this.nome = nome;
        this.energia = 100;
        quantidade++;
    }
    
    static int getQt() {
        return quantidade;
    }

    public int getEnergia() {
        if(energia >=0){
            return energia = 0;
        }
        else{
            return energia;
        }
    }
    
    public abstract void atacar(Oni oni);
    
    @Override
    public String toString() {
        return "O Oni "+ getClass().getSimpleName()+ "possui energia de" + energia;
    }

    public String getNome() {
        return nome;
    }

    public int getPoder() {
        return poder;
    }

    public int getAtaque() {
        return ataque;
    }

    public static void setQuantidade(int quantidade) {
        Oni.quantidade = quantidade;
    }

    public void setPoder(int poder) {
        this.poder = poder;
    }

    public void setEnergia(int energia) {
        this.energia = energia;
    }

    public void setAtaque(int ataque) {
        this.ataque = ataque;
    }
    
    

    

    
    
    
    
    
    
    
    
    
}
