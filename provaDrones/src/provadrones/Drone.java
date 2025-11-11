/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package provadrones;

/**
 *
 * @author isama
 */
public abstract class Drone {
    
    protected final int numserie;
    protected final int anofabricacao;

    public Drone(int numserie, int anofabricacao) {
        this.numserie = numserie;
        this.anofabricacao = anofabricacao;
    }

    public int getNumserie() {
        return numserie;
    }

    public int getAnofabricacao() {
        return anofabricacao;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        final Drone other = (Drone) obj;
        return this.numserie == other.numserie;
    }

    @Override
    public String toString() {
        return "Drone{" + "numserie=" + numserie + ", anofabricacao=" + anofabricacao + '}';
    }
    
    
    
    public abstract double getValor();
    
}
