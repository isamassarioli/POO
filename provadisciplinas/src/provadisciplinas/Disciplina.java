/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provadisciplinas;

/**
 *
 * @author isama
 */
public abstract class Disciplina {
    
    protected String lema;
    protected  String ementa;
    protected String cprogramatico;
    protected static int disciplinas;
    String nome;

    public Disciplina(String ementa, String cprogramatico) {
        this.cprogramatico = cprogramatico;
        this.ementa = ementa;
        disciplinas++;
    }
    
     public String getNome(){
        return nome;
    }

    @Override
    public String toString() {
        return "" + nome + " tem" + " Ementa=" + ementa + ", conteúdo programático=" + cprogramatico + '}';
    }
    

    public String getLema() {
        return lema;
    }
    
    public static int getQtDisciplinas(){
        return disciplinas;
    }

    public String getEmenta() {
        return ementa;
    }

    public String getCprogramatico() {
        return cprogramatico;
    }

    public static int getDisciplinas() {
        return disciplinas;
    }
    
    
    
    
    
    
}
