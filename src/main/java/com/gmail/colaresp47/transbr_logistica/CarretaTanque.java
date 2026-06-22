package com.gmail.colaresp47.transbr_logistica;

public class CarretaTanque extends Veiculo {
    
    private boolean inspecaoAtiva;

    public CarretaTanque(boolean inspecaoAtiva, int modelo, String placa, 
            double capacidadeMaximaPeso) {
        super(modelo, placa, capacidadeMaximaPeso);
        this.inspecaoAtiva = inspecaoAtiva;
    }

    public boolean isInspecaoAtiva() {
        return inspecaoAtiva;
    }

    public void setInspecaoAtiva(boolean inspecaoAtiva) {
        this.inspecaoAtiva = inspecaoAtiva;
    }
    
}
