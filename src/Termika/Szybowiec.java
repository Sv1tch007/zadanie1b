package Termika;

import java.util.Random;

public abstract class Szybowiec {
    protected Element[][] teren;
    protected int x;
    protected int y;
    protected double wysokosc;
    protected boolean leci = true;

    protected static final Random random = new Random();
    protected int counter = 0;

    public Szybowiec(Teren t, double startWysokosc){
        this.teren = t.getPole();
        this.x = 0;
        this.y = random.nextInt(teren.length);
        this.wysokosc = startWysokosc;
    }

    public void glide(){
        if(!leci){
            return;
        }
        counter++;

        if(random.nextDouble() < 0.6){
            x++;
        }

        if(counter % 3 == 0){
            int move = random.nextInt(4);
            int strona = random.nextInt(3);

            if(strona == 0){
                y -= move;
            }
            else if(strona == 1){
                y += move;
            }
        }

        if(x >= teren[0].length || y >= teren.length || y < 0 || x < 0){
            System.out.println("Wyjscie poza strefe.");
            leci = false;
            return;
        }

        wysokosc += teren[y][x].getUpCurrent();

        if(wysokosc < 0){
            wysokosc = 0;
        }

        if(wysokosc == 0){
            System.out.println("Ooops, ladowanie w polu!");
            wypisanie();
            leci = false;
        }
    }

    protected abstract void wypisanie();

}
