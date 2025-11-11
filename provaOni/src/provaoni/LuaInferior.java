/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provaoni;

/**
 *
 * @author isama
 */
public class LuaInferior extends Oni{
    
    public LuaInferior(String nome, int poder) {
        super(nome);
        this.poder = poder;
        this.energia = 200;
    }

    @Override
    public void atacar(Oni oni) {
        if (oni.getClass().getSimpleName().equals("Simples")){
            oni.energia -= this.getPoder();
        } else if (oni.getClass().getSimpleName().equals("LuaInferior")){
            oni.energia -= this.getPoder() / 2;
        } else if (oni.getClass().getSimpleName().equals("LuaSuperior")){
            oni.energia -= this.getPoder() * 0.1;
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
