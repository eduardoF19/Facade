package padroesestruturais.facade;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class HospedeTest {

    @Test
    void devePermitirCheckInSemPendencias() {

        Hospede hospede = new Hospede();

        boolean resultado = hospede.realizarCheckIn();

        assertTrue(resultado);
    }
}