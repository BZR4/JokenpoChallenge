import model.Algoritmo;
import model.Papel;
import model.Tesoura;
import model.TipoJogada;

public class AlgoritmoFactory {
    public static Algoritmo criaAlgoritmo(TipoJogada tipo) {
        return switch (tipo) {
            case PAPEL -> new Papel();
            case TESOURA -> new Tesoura();
            default -> throw new IllegalArgumentException("Tipo de jogada inválida");
        };
    }
}
