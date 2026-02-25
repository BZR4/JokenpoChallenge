package model;
public class Tesoura implements Algoritmo {

    @Override
    public String executar(TipoJogada tipo) {
        String resposta = "";
        switch (tipo) {
            case PAPEL -> resposta = "Ganhou! Tesoura corta o Papel";
            case LAGARTO -> resposta = "Ganhou! Tesoura decapta o Lagarto";
            case PEDRA -> resposta = "Perdeu! Pedra quebra a Tesoura";
            case SPOCK -> resposta = "Perdeu! Spock derrete a Tesoura";
            default -> resposta = "Empate! Tesoura empata com Tesoura";
        }

        return resposta;
    }
    
}
