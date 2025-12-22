package MODEL;

import java.util.ArrayList;
import java.util.List;
import STATE.state;
import STATE.disponible;
import STATE.hors_Service;
import VISITOR.AbstractVisitorStation;
import VISITOR.abstractVisitorCentreControle;
import STATE.DoublonEtatException;


public class station {

    private String id;
    protected static int compteurstation = 0;
    
    private java.util.List<Emplacement> emplacements;

   /** 🔹 Station par défaut : 15 emplacements vides */
    public station() {
         this.emplacements = new ArrayList<>();
        for (int i = 0; i < 15; i++) {
            this.emplacements.add(new Emplacement(i));
        }
        compteurstation++;
        this.id = "STATION" + compteurstation;
    }
   
         /** 🔹 Station avec nb emplacements vides */
    public station(int nbEmplacements) {
        if (nbEmplacements < 0 || nbEmplacements > 15) {
        throw new IllegalArgumentException("Une station doit avoir entre 0 et 15 emplacements");
    }
    this.emplacements = new ArrayList<>();
    for (int i = 0; i < nbEmplacements; i++) {
        this.emplacements.add(new Emplacement(i));
    }
    compteurstation++;
        this.id = "STATION" + compteurstation;
    }
    
    

    public station(List<Emplacement> emplacements) throws stationnomore15emplacement {
        compteurstation++;
        
        if(emplacements.size()>15){
            throw new stationnomore15emplacement("une station ne doit pas avoir plus de 15 emplaceemnt");
        }
        this.emplacements = emplacements;
        this.id="STATION"+this.compteurstation;
    }


    



    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

 



    public List<Emplacement> getEmplacements() {
        return emplacements;
    }

    public void setEmplacements(List<Emplacement> emplacements) throws stationnomore15emplacement {
         if(emplacements.size()>15){
            throw new stationnomore15emplacement("une station ne doit pas avoir plus de 15 emplaceemnt");
        }
        this.emplacements = emplacements;
    }
     /** Index hors-servicables : contient Disponible ET nbIntervallesConsecutifs(Disponible) > 10 */
      /** Index des emplacements hors-servicables : contient Disponible ET nbIntervallesConsecutifs(Disponible) > 10 */
    public List<Integer> getListhorsservisable() throws DoublonEtatException {
        List<Integer> res = new ArrayList<>();

        for (Emplacement e : emplacements) {
            if (!e.estOccupe()) continue;

            Velo v;
            try {
                v = e.getVelo();
            } catch (empltyEmplacementExeption ex) {
                continue;
            }

            state etat = v.getState();
            if (etat == null) continue;

            hors_Service d = etat.getSousEtat(hors_Service.class);
            if (d != null && d.getNbIntervallesConsecutifs() > 10) {
                res.add(e.getIndex());
            }
        }

        return res;
    }

  
    /** Index des emplacements vides : on peut déposer */
     public List<Integer> getListDeposable() {
        List<Integer> res = new ArrayList<>();
        for (Emplacement e : emplacements) {
            if (!e.estOccupe()) {
                res.add(e.getIndex());
            }
        }
        return res;
    }

   /** Index des emplacements où on peut retirer : vélo présent + contient Disponible */
       public List<Integer> getListretirable() throws DoublonEtatException {
        List<Integer> res = new ArrayList<>();

        for (Emplacement e : emplacements) {
            if (!e.estOccupe()) continue;

            Velo v;
            try {
                v = e.getVelo();
            } catch (empltyEmplacementExeption ex) {
                continue;
            }

            state etat = v.getState();
            if (etat != null && etat.contient(disponible.class)) {
                res.add(e.getIndex());
            }
        }


        return res;
    }
    // Dans model/Station.java (ajoute cette méthode)
public Emplacement getEmplacementByIndex(int index) throws EmplacementInexistantException {
    if (index < 0 || index >= emplacements.size()) {
        throw new EmplacementInexistantException("Index emplacement invalide: " + index);
    }
    return emplacements.get(index);
}



   
  /** Index volables : contient Disponible ET nbIntervallesConsecutifs(Disponible) > 2 */
public List<Integer> getListvolable()  throws DoublonEtatException{
    List<Integer> res = new ArrayList<>();

    for (Emplacement e : emplacements) {
        if (!e.estOccupe()) continue;

        Velo v;
        try {
            v = e.getVelo();
        } catch (empltyEmplacementExeption ex) {
            continue;
        }

        state etat = v.getState();
        if (etat == null) continue;

        // 1) On s'assure d'abord que l'état contient "disponible"
        if (!etat.contient(disponible.class)) {
            continue;
        }

        // 2) Ensuite on récupère facilement l'objet "disponible"
        disponible d = etat.getSousEtat(disponible.class);

        // (sécurité : en théorie d != null si contient == true)
        if (d != null && d.getNbIntervallesConsecutifs() > 2) {
            // 3) On ajoute l'index seulement si le compteur > 2
            res.add(e.getIndex());
        }
    }

    return res;
}


    /**
 * Pourcentage d'occupation de la station.
 * Un emplacement est occupé si estOccupe() == true.
 *
 * @return pourcentage d'occupation (double entre 0 et 100)
 */
public double getPourcentageOccupation() {

    if (emplacements == null || emplacements.isEmpty()) {
        return 0.0;
    }

    int capacite = emplacements.size();
    int nbOccupes = 0;

    for (Emplacement e : emplacements) {
        if (e.estOccupe()) {
            nbOccupes++;
        }
    }

    return (nbOccupes * 100.0) / capacite;
}


    @Override
    public String toString() {
        return super.toString();
    }
 
public int getCapacite() {
    return emplacements.size();
}

public int getNbOccupes() {
    int c = 0;
    for (Emplacement e : emplacements) if (e.estOccupe()) c++;
    return c;
}
public void accept(int index,AbstractVisitorStation av) throws EmplacementInexistantException, EmplacementNonVolableException, empltyEmplacementExeption, DoublonEtatException {
    av.visit(index,this);
}



public int getNbLibres() {
    return getCapacite() - getNbOccupes();
}

}
