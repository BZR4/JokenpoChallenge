package model;

public enum TipoJogada {
    PAPEL(1), 
    TESOURA(2),
    PEDRA(3),
    LAGARTO(4), 
    SPOCK(5);

    private final Integer id;

    TipoJogada(Integer id) {
        this.id = id;
    }
    
    public Integer getId() {
        return id;
    }

    public static TipoJogada fromId(Integer id) {
        for(TipoJogada t : values()) {
            if(t.getId().equals(id)) {
                return t;
            }
        }
        throw new IllegalArgumentException("Invalid id");
    }
}
