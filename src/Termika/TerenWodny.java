package Termika;

public class TerenWodny extends ObjektWodny{
    private final String reprezentacja = "6";

    public TerenWodny(){
        super();
    }

    @Override
    protected double getUpCurrent(){
        return (double)temperatura / 10 - (1 + random.nextDouble() * 2);
    }

    @Override
    public String toString(){
        return reprezentacja;
    }
}
