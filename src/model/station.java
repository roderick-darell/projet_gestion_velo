package model;

import java.util.ArrayList;
import java.util.List;
import state.*;

public class station {

    private String id;
    protected static int compteurstation = 0;
    
    private java.util.List<Emplacement> emplacements;

   /** 🔹 Station par défaut : 15 emplacements vides */
    public station() {
        this(15);
    }
   
         /** 🔹 Station avec nb emplacements vides */
    public station(int nbEmplacements) {
        if (nbEmplacements < 0 || nbEmplacements > 15) {
            throw new IllegalArgumentException(
                "Une station doit avoir entre 0 et 15 emplacements"
            );
        }

        compteurstation++;
        this.id = "STATION" + compteurstation;

        this.emplacements = new ArrayList<>();
        for (int i = 0; i < nbEmplacements; i++) {
            this.emplacements.add(new Emplacement());
        }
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

    public List<Emplacement> getListDeposable() {
        return null;
    }

    public List<Emplacement> getListretirable() {
        return null;
    }

   
    public List<Emplacement> getListvolable() {
        return null;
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
