package model;

import java.util.ArrayList;
import java.util.List;
import state.StateUtils;
import state.disponible;
import state.state;
import state.DoublonEtatException;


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
    public List<Integer> getListhorsservisable() {
        List<Integer> res = new ArrayList<>();
        for (Emplacement e : emplacements) {
            if (!e.estOccupe()) continue;

            Velo v;
            try {
                v = e.getVelo();
            } catch (empltyEmplacementExeption ex) {
                continue;
            }

            disponible d = StateUtils.getSousEtat(v.getState(), disponible.class);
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
    public List<Integer> getListretirable(){
        List<Integer> res = new ArrayList<>();
        for (Emplacement e : emplacements) {
            if (!e.estOccupe()) continue;

            Velo v;
            try {
                v = e.getVelo();
            } catch (empltyEmplacementExeption ex) {
                continue;
            }

            state s = v.getState();
            if (StateUtils.contientSousEtat(s, disponible.class)) {
                res.add(e.getIndex());
            }
        }
        return res;
    }


   
    /** Index volables : contient Disponible ET nbIntervallesConsecutifs(Disponible) > 2 */
    public List<Integer> getListvolable() {
        List<Integer> res = new ArrayList<>();
        for (Emplacement e : emplacements) {
            if (!e.estOccupe()) continue;

            Velo v;
            try {
                v = e.getVelo();
            } catch (empltyEmplacementExeption ex) {
                continue;
            }

            disponible d = StateUtils.getSousEtat(v.getState(), disponible.class);
            if (d != null && d.getNbIntervallesConsecutifs() > 2) {
                res.add(e.getIndex());
            }
        }
        return res;
    }

    public double getPourcentageOccupation() {
        return 0.0;
    }

    public void depotAleatoire() {
    }

    public void retraitAleatoire() {
    }

    public void volAleatoire() {
    }

    public void notifyEvent() {
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
