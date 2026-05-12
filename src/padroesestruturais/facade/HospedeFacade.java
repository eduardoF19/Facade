package padroesestruturais.facade;

public class HospedeFacade {

    public static boolean verificarPendenciasCheckIn(Hospede hospede) {

        if (Recepcao.getInstancia().verificarHospedeComPendencia(hospede)) {
            return false;
        }

        if (Restaurante.getInstancia().verificarHospedeComPendencia(hospede)) {
            return false;
        }

        if (Limpeza.getInstancia().verificarHospedeComPendencia(hospede)) {
            return false;
        }

        return true;
    }
}