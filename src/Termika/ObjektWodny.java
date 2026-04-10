package Termika;

public abstract class ObjektWodny extends Element{
    protected boolean dotacje;

    public ObjektWodny(){
        super();
        this.dotacje = random.nextBoolean();
    }

    @Override
    protected int getMaxTemperatura(){
        return 24;
    }
}
