package padroesestruturais.facade;

public class Limpeza extends Setor {

    private static Limpeza limpeza = new Limpeza();

    private Limpeza() {}

    public static Limpeza getInstancia() {
        return limpeza;
    }
}