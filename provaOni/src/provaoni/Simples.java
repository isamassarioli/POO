/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provaoni;

/**
 *
 * @author isama
 */
public class Simples extends Oni{
    
    public Simples(String nome) {
        super(nome);
        this.poder = 10; //meu ataque precisa atacar o inimigo!!
        
    }
    @Override
    public void atacar(Oni oni) {
        if (oni.getClass().getSimpleName().equals("Simples")){
            oni.energia -= this.getPoder();
        }
        if (oni.energia < 0) oni.energia = 0;
    }
    
     public static int getQuantidade() {
        return quantidade;
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public int getPoder() {
        return poder;
    }

    @Override
    public int getEnergia() {
        return energia;
    }

    @Override
    public int getAtaque() {
        return ataque;
    }

    public static void setQuantidade(int quantidade) {
        Oni.quantidade = quantidade;
    }

    @Override
    public void setPoder(int poder) {
        this.poder = poder;
    }

    @Override
    public void setEnergia(int energia) {
        this.energia = energia;
    }

    @Override
    public void setAtaque(int ataque) {
        this.ataque = ataque;
    }
    
    
    
    
    
}
