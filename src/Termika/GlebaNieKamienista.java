package Termika;

public class GlebaNieKamienista extends Gleba{
    private final String reprezentacja = "2";

    public GlebaNieKamienista(){
        super();
        this.gestosc = 1 + random.nextDouble() * 0.4;
    }

    @Override
    public String toString(){
        return reprezentacja;
    }
}
