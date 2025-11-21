public abstract class VeloDecorator implements Velo {

    protected Velo veloDecore;

    public VeloDecorator(Velo veloDecore) {
        this.veloDecore = veloDecore;
    }

    public Velo getVeloDecore() {
        return veloDecore;
    }

    public void setVeloDecore(Velo veloDecore) {
        this.veloDecore = veloDecore;
    }

    @Override
    public int getPrix() {
        return veloDecore.getPrix();
    }
}

