package Termika;

import java.util.Random;

public abstract class Element {
    protected int temperatura;
    protected static final Random random = new Random();

    public Element(){
        this.temperatura = generateTemperatura();
    }

    protected int generateTemperatura(){
        return random.nextInt(getMaxTemperatura() + 1);
    }

    public void modifyTemperature(int deltaT){
        if(temperatura + deltaT < 0){
            temperatura = 0;
        }
        else if(temperatura + deltaT > getMaxTemperatura()){
            temperatura = getMaxTemperatura();
        }
        else{
            temperatura += deltaT;
        }
    }

    protected abstract int getMaxTemperatura();
    protected abstract double getUpCurrent();


    public abstract String toString();
}
