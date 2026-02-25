import java.util.Random;
import java.util.Scanner;

import model.*;

public class App {

    static final Integer PAPEL = 1;
    static final Integer TESOURA = 2;
    static final Integer PEDRA = 3;
    static final Integer LAGARTO = 4;
    static final Integer SPOCK = 5;

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Escolha uma das opções [ 1-PAPEL, 2-TESOURA, 3-PEDRA, 4-LAGARTO, 5-SPOCK ]\n");
        int jogada = in.nextInt();
        int computador = new Random().nextInt(2) + 1;
        TipoJogada jogadaComputador = TipoJogada.fromId(computador);
        System.out.println("O COMPUTADOR escolheu: " + computador);

        Algoritmo algoritmo = AlgoritmoFactory
                .criaAlgoritmo(TipoJogada.fromId(jogada));

        Jokenpo jokenpo = new Jokenpo();
        jokenpo.setAlgoritmo(algoritmo);

        jokenpo.jogar(jogadaComputador);
        in.close();
    }
}