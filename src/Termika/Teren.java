package Termika;

import java.util.Random;

public class Teren {
    private int dlugosc;
    private int szerokosc;
    private Element[][] pole;

    private static final int minWymiar = 10;
    private static final int maxWymiar = 100;
    private static final Random random = new Random();

    public Teren(int dlugosc, int szerokosc){
        int checkDlugosc = checkWymiar(dlugosc);
        int checkSzerokosc = checkWymiar(szerokosc);
        if(checkDlugosc == -1){
            this.dlugosc = minWymiar;
        }
        else if(checkDlugosc == 1){
            this.dlugosc = maxWymiar;
        }
        else if(checkDlugosc == 0){
            this.dlugosc = dlugosc;
        }

        if(checkSzerokosc == -1){
            this.szerokosc = minWymiar;
        }
        else if(checkSzerokosc == 1){
            this.szerokosc = maxWymiar;
        }
        else if(checkSzerokosc == 0){
            this.szerokosc = szerokosc;
        }

        this.pole = new Element[this.dlugosc][this.szerokosc];
        generatePole();
    }

    public int checkWymiar(int wymiar){
        if(wymiar < 10){
            return -1;
        }
        else if(wymiar > 100){
            return 1;
        }
        return 0;
    }

    public void generatePole(){
        for(int i = 0; i < pole.length; i++){
            for(int j = 0; j < pole[i].length; j++){
                int opt = random.nextInt(6);
                if(opt == 1){
                    pole[i][j] = new Piasek();
                }
                else if(opt == 2){
                    pole[i][j] = new GlebaNieKamienista();
                }
                else if(opt == 3){
                    pole[i][j] = new GlebaKamienista();
                }
                else if(opt == 4){
                    pole[i][j] = new PodmoklaLaka();
                }
                else if(opt == 5){
                    pole[i][j] = new TerenWodny();
                }
                else{
                    pole[i][j] = new GlebaPylasta();
                }
            }
        }
    }

    public void wypiszPole(){
        for(int i = 0; i < pole.length; i++){
            for(int j = 0; j < pole[i].length; j++){
                System.out.print(pole[i][j] + " ");
            }
            System.out.println();
        }
    }

    public void modifyAtmosphere(){
        for(int i = 0; i < pole.length; i++){
            for(int j = 0; j < pole[i].length; j++){
                pole[i][j].modifyTemperature(-2 + random.nextInt(7));
            }
        }
    }

    public Element[][] getPole(){
        return pole;
    }
}
