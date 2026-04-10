package Termika;

public class GlebaPylasta extends Gleba{
    private final String reprezentacja = "4";
    private boolean uzytekRolny;

    public GlebaPylasta(){
        super();
        this.gestosc = 1.2 + random.nextDouble() * (1.6 - 1.2);
        this.uzytekRolny = random.nextBoolean();
    }

    @Override
    public String toString(){
        return reprezentacja;
    }
}
