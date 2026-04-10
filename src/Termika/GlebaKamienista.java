package Termika;

public class GlebaKamienista extends Gleba{
    private final String reprezentacja = "3";
    private static final double GESTOSC_MIN = 1.5;

    public GlebaKamienista(){
        super();
        this.gestosc = GESTOSC_MIN + random.nextDouble() * 2;
    }

    @Override
    public String toString(){
        return reprezentacja;
    }
}
