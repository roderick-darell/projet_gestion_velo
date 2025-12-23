package DECORATOR;

import MODEL.Velo;
import STATE.state;

/**
 * Adapter: permet d'avoir un velo "decoré" qui reste un Velo (donc compatible Emplacement),
 * mais dont le prix + l'affichage viennent des decorators (panier, etc.).
 */
public class VeloDecorated extends Velo {

    private final Velo base;          // le vrai velo (etat, id)
    private final element decorated;  // chaine de decorators

    public VeloDecorated(Velo base, element decorated) {
        super(base.getState(), base.getPrix()); // 
        this.base = base;
        this.decorated = decorated;
        this.id = base.getId(); // on garde le meme id
    }

    // prix calcule par le decorator
    @Override
    public double getPrix() {
        return decorated.getPrix();
    }

    // eta celui du velo de base
    @Override
    public state getState() {
        return base.getState();
    }

    @Override
    public void setState(state s) {
        base.setState(s);
    }

    @Override
    public String toString() {
        // affichage complet venant du decorator (qui appelle base.toString())
        return decorated.toString();
    }

    public Velo getBase() {
        return base;
    }

    public element getDecorated() {
        return decorated;
    }
}
