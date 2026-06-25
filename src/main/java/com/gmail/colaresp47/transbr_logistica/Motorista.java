package com.gmail.colaresp47.transbr_logistica;

import java.io.Serializable;

public class Motorista implements Serializable {
    
    private String nome, cnh;
    private boolean MOPP;

    public Motorista(String nome, String cnh, boolean MOPP) {
        this.nome = nome;
        this.cnh = cnh;
        this.MOPP = MOPP;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCnh() {
        return cnh;
    }

    public void setCnh(String cnh) {
        this.cnh = cnh;
    }

    public boolean isMOPP() {
        return MOPP;
    }

    public void setMOPP(boolean MOPP) {
        this.MOPP = MOPP;
    }

    @Override
    public String toString() {
        return "Motorista{" + "nome=" + nome + ", cnh=" + cnh + ", MOPP=" + MOPP + '}';
    }
    
    
    
}
