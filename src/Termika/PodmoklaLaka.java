package Termika;

public class PodmoklaLaka extends ObjektWodny{
    private final String reprezentacja = "5";

    public PodmoklaLaka(){
        super();
    }

    @Override
    protected double getUpCurrent(){
        return (double) temperatura / 10 - (1 + random.nextDouble() * 4);
    }

    @Override
    public String toString(){
        return reprezentacja;
    }
}
