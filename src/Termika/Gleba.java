package Termika;

public abstract class Gleba extends Element{
    protected double gestosc;


    @Override
    protected double getUpCurrent(){
        return 0.62 * temperatura / 7;
    }

    @Override
    protected int getMaxTemperatura(){
        return 36;
    }
}
