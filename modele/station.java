package modele;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe représentant une station de location de vélos
 */
public class Station {
    private int id;
    private int capacité;
    private List<Emplacement> emplacements;
    private String statut; // "NORMAL", "VIDE", "PLEINE"
    private int intervallesVide;
    private int intervallesPleine;
    
    public Station(int id, int capacité) {
        this.id = id;
        this.capacité = Math.max(10, Math.min(20, capacité)); // Capacité entre 10 et 20
        this.emplacements = new ArrayList<>();
        this.statut = "NORMAL";
        this.intervallesVide = 0;
        this.intervallesPleine = 0;
        
        // Initialiser les emplacements
        for (int i = 0; i < this.capacité; i++) {
            emplacements.add(new Emplacement(i + 1));
        }
    }
    
    /**
     * Dépose un vélo dans un emplacement libre
     */
    public boolean deposerVelo(Vélo vélo) {
        for (Emplacement emp : emplacements) {
            if (!emp.isOccupe() && vélo.getEtat().equals("DISPONIBLE")) {
                emp.deposerVelo(vélo);
                mettreAJourStatut();
                return true;
            }
        }
        mettreAJourStatut();
        return false;
    }
    
    /**
     * Retire un vélo d'un emplacement occupé
     */
    public Vélo retirerVelo(int numeroEmplacement) {
        if (numeroEmplacement >= 1 && numeroEmplacement <= emplacements.size()) {
            Emplacement emp = emplacements.get(numeroEmplacement - 1);
            if (emp.isOccupe() && emp.getVelo().estLouable()) {
                Vélo vélo = emp.retirerVelo();
                mettreAJourStatut();
                return vélo;
            }
        }
        mettreAJourStatut();
        return null;
    }
    
    /**
     * Retire un vélo aléatoire de la station
     */
    public Vélo retirerVeloAleatoire() {
        List<Emplacement> emplacementsOccupes = new ArrayList<>();
        for (Emplacement emp : emplacements) {
            if (emp.isOccupe() && emp.getVelo().estLouable()) {
                emplacementsOccupes.add(emp);
            }
        }
        
        if (!emplacementsOccupes.isEmpty()) {
            int index = (int) (Math.random() * emplacementsOccupes.size());
            Vélo vélo = emplacementsOccupes.get(index).retirerVelo();
            mettreAJourStatut();
            return vélo;
        }
        mettreAJourStatut();
        return null;
    }
    
    /**
     * Met à jour le statut de la station
     */
    private void mettreAJourStatut() {
        int nbOccupes = getNombreVelos();
        
        if (nbOccupes == 0) {
            intervallesVide++;
            intervallesPleine = 0;
            statut = "VIDE";
        } else if (nbOccupes == capacité) {
            intervallesPleine++;
            intervallesVide = 0;
            statut = "PLEINE";
        } else {
            intervallesVide = 0;
            intervallesPleine = 0;
            statut = "NORMAL";
        }
    }
    
    /**
     * Vérifie si la station est vide depuis trop longtemps
     */
    public boolean estVideDepuisTropLongtemps() {
        return intervallesVide >= 2;
    }
    
    /**
     * Vérifie si la station est pleine depuis trop longtemps
     */
    public boolean estPleineDepuisTropLongtemps() {
        return intervallesPleine >= 2;
    }
    
    /**
     * Réinitialise les compteurs d'intervalles
     */
    public void reinitialiserCompteurs() {
        this.intervallesVide = 0;
        this.intervallesPleine = 0;
        this.statut = "NORMAL";
    }
    
    // Getters
    public int getId() { return id; }
    public int getCapacite() { return capacité; }
    public int getNombreVelos() {
        return (int) emplacements.stream().filter(Emplacement::isOccupe).count();
    }
    public int getNombreEmplacementsLibres() {
        return capacité - getNombreVelos();
    }
    public String getStatut() { return statut; }
    public List<Emplacement> getEmplacements() { return emplacements; }
    public int getIntervallesVide() { return intervallesVide; }
    public int getIntervallesPleine() { return intervallesPleine; }
    
    @Override
    public String toString() {
        return String.format("Station{id=%d, capacité=%d, vélos=%d, statut=%s}", 
                           id, capacité, getNombreVelos(), statut);
    }
}