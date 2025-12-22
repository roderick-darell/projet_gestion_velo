package DECORATOR;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.StringJoiner;

public class composite extends Decorator {

    private List<Decorator> decorators;

    /** Constructeur vide */
    public composite() {
        this.decorators = new ArrayList<>();
    }

    /** Constructeur avec liste initiale */
    public composite(ArrayList<Decorator> decorators) {
        this.decorators = new ArrayList<>();
        if (decorators != null) {
            for (Decorator d : decorators) {
                if (d != null) this.decorators.add(d);
            }
        }
    }

    /** Ajout d'un décorateur */
    public void add(Decorator decorator) {
        Objects.requireNonNull(decorator, "decorator ne peut pas être null");

        // on applatit la liste si on ajoe un composite si on ajoute un autre composite
        if (decorator instanceof composite c) {
            for (Decorator d : c.getDecorators()) {
                this.decorators.add(d);
            }
            return;
        }

        this.decorators.add(decorator);
    }

    /** Récupère un décorateur par index */
    public Decorator retrieve(int index) {
        return decorators.get(index);
    }

    public List<Decorator> getDecorators() {
        return decorators;
    }

    /** Prix total */
    @Override
    public double getPrix() {
        double somme = 0.0;
        for (Decorator d : decorators) {
            somme += d.getPrix();
        }
        return somme;
    }

    /**
     * Affichage demandé :
     * Composite : porte-bagage, panier, ... , 12.5€
     */
    @Override
    public String toString() {
        if (decorators == null || decorators.isEmpty()) {
            return "Composite : aucun décorateur, " + getPrix() + "€";
        }

        StringJoiner joiner = new StringJoiner(", ");
        for (Decorator d : decorators) {
            joiner.add(d.toString());
        }

        return "Composite : " + joiner + ", " + getPrix() + "€";
    }
}