package Termika;

public class Piasek extends Element{
    private Sypkosc sypkosc;
    private final String reprezentacja = "1";

    public Piasek(){
        super();
        Sypkosc[] values = Sypkosc.values();
        this.sypkosc = values[random.nextInt(values.length)];
    }

    @Override
    protected int getMaxTemperatura(){
        return 48;
    }

    @Override
    protected double getUpCurrent(){
        return 0.22 * temperatura * random.nextDouble();
    }

    @Override
    public String toString(){
        return reprezentacja;
    }
}
