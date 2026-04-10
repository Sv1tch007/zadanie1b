import Termika.Bocian;
import Termika.Szybowiec;
import Termika.Teren;

public class Main{
    public static void main(String[] args){
        Teren t = new Teren(20, 20);
        Szybowiec szybowiec = new Bocian(t, 20);

        for(int i = 0; i < 5; i++){
            t.modifyAtmosphere();
            szybowiec.glide();
        }

    }
}
