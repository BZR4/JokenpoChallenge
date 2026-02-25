package model;

public class Jokenpo {

    private Algoritmo algoritmo;

    public void setAlgoritmo(Algoritmo algoritmo) {
        this.algoritmo = algoritmo;
    }

    public void jogar(TipoJogada tipo) {
        System.out.println(algoritmo.executar(tipo));
    }
    
}
