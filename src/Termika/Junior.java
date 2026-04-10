package Termika;

public class Junior extends Szybowiec{
    public Junior(Teren t, double h){
        super(t, h);
    }

    @Override
    public void glide(){
        super.glide();
    }

    @Override
    public void wypisanie(){
        System.out.println("Junior dal w pole.");
    }
}
