package padroesestruturais.facade;

import java.util.ArrayList;
import java.util.List;

public abstract class Setor {

    private List<Hospede> hospedesComPendencia = new ArrayList<>();

    public void addHospedePendente(Hospede hospede) {
        hospedesComPendencia.add(hospede);
    }

    public boolean verificarHospedeComPendencia(Hospede hospede) {
        return hospedesComPendencia.contains(hospede);
    }
}
