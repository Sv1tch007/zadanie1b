package Termika;

public class Bocian extends Szybowiec{
    public Bocian(Teren t, double h){
        super(t, h);
    }

    @Override
    public void glide(){
        super.glide();
    }

    @Override
    protected void wypisanie(){
        System.out.println("Bocian wyladowal.");
    }
}
