package STATE;

public class loue extends state{
    public int nblocres;
    public loue(int nb){
        super();
        this.nblocres=nb;
    }
    public void decremente(){
        this.nblocres-=1;
    }
    @Override
     protected String libelle(){
         return "loue"; }

}
