package com.gmail.colaresp47.transbr_logistica;

public class CargaPerigosa extends Carga implements Seguravel {
    
    private String numeroONU;
    private boolean licencaAmbiental;

    public CargaPerigosa(String numeroONU, boolean licencaAmbiental, int tipo, 
            double peso, double valor) {
        super(tipo, peso, valor);
        this.numeroONU = numeroONU;
        this.licencaAmbiental = licencaAmbiental;
    }

    public String getNumeroONU() {
        return numeroONU;
    }

    public void setNumeroONU(String numeroONU) {
        this.numeroONU = numeroONU;
    }

    public boolean isLicencaAmbiental() {
        return licencaAmbiental;
    }

    public void setLicencaAmbiental(boolean licencaAmbiental) {
        this.licencaAmbiental = licencaAmbiental;
    }
    
    @Override
    public double calcularSeguro(){
        return valor * 0.1;
    }
    
}
