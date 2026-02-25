package model;

public class Papel implements Algoritmo {

    @Override
    public String executar(TipoJogada tipo) {
        return switch (tipo) {
            case PEDRA -> "Ganhou! Papel embrulha a Pedra";
            case SPOCK -> "Ganhou! Papel refuta o Spock";
            case LAGARTO -> "Perdeu! Lagarto come o papel!";
            case TESOURA -> "Perdeu! Tesoura corta o papel!";
            default -> "Empate! Papel empata com Papel";
        };
    }

}
