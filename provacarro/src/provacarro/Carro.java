/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package provacarro;

/**
 *
 * @author isama
 */
public abstract class Carro {

   protected double aceleracao;
   protected double velmax;
   protected double dirigibilidade;
   protected double propulsao;

    @Override
    public String toString() {
        return "Aceleracao =" + aceleracao + ", Velocidade Máxima =" + velmax + ", Dirigibilidade=" + dirigibilidade + ", Propulsao=" + propulsao;
    }
   
   

    public Carro(double aceleracao, double velmax, double dirigibilidade, double propulsao) {
        this.aceleracao = aceleracao;
        this.velmax = velmax;
        this.dirigibilidade = dirigibilidade;
        this.propulsao = propulsao;
    }
   
   
   // Um carro pode ser tunado e ter, por exemplo, maior acelaraçao
    // e velocidade que outro do mesmo modelo


    public double getAceleracao() {
        return aceleracao;
    }

    public void setAceleracao(double aceleracao) {
        this.aceleracao = aceleracao;
    }

    public double getVelmax() {
        return velmax;
    }

    public void setVelmax(double velmax) {
        this.velmax = velmax;
    }

    public double getDirigibilidade() {
        return dirigibilidade;
    }

    public void setDirigibilidade(double dirigibilidade) {
        this.dirigibilidade = dirigibilidade;
    }

    public double getPropulsao() {
        return propulsao;
    }

    public void setPropulsao(double propulsao) {
        this.propulsao = propulsao;
    }

    public abstract double getPreco(); //por ter um método abstrato, a classe inteira é abstrata.
   
}
    
