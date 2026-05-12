package padroesestruturais.facade;

public class Hospede {

    public boolean realizarCheckIn() {
        return HospedeFacade.verificarPendenciasCheckIn(this);
    }
}