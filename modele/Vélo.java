3package modele;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe représentant un vélo du système de location
 */
public abstract class Vélo {
    protected int id;
    protected String type;
    protected boolean panier;
    protected boolean porteBagages;
    protected String état; // "DISPONIBLE", "LOUE", "HORS_SERVICE", "EN_REPARATION", "VOLE"
    protected double prixBase;
    protected int nombreLocations;
    protected static final int MAX_LOCATIONS_AVANT_PANNE = 10;
    
    // Accessoires supplémentaires
    protected List<String> accessoires;
    
    public Vélo(int id, String type, boolean panier, boolean porteBagages, double prixBase) {
        this.id = id;
        this.type = type;
        this.panier = panier;
        this.porteBagages = porteBagages;
        this.état = "DISPONIBLE";
        this.prixBase = prixBase;
        this.nombreLocations = 0;
        this.accessoires = new ArrayList<>();
        calculerPrixFinal();
    }
    
    /**
     * Calcule le prix final en fonction des accessoires
     */
    public double calculerPrixFinal() {
        double prix = prixBase;
        if (panier) prix += 1.0;
        if (porteBagages) prix += 1.5;
        for (String accessoire : accessoires) {
            prix += 0.5; // Prix supplémentaire par accessoire
        }
        return prix;
    }
    
    /**
     * Méthode pour louer le vélo
     */
    public boolean louer() {
        if (estLouable()) {
            this.état = "LOUE";
            this.nombreLocations++;
            return true;
        }
        return false;
    }
    
    /**
     * Méthode pour retourner le vélo
     */
    public void retourner() {
        if ("LOUE".equals(this.état)) {
            this.état = "DISPONIBLE";
            // Vérifier si le vélo doit passer en maintenance
            if (nombreLocations >= MAX_LOCATIONS_AVANT_PANNE) {
                this.état = "HORS_SERVICE";
            }
        }
    }
    
    /**
     * Vérifie si le vélo peut être loué
     */
    public boolean estLouable() {
        return "DISPONIBLE".equals(this.état);
    }
    
    /**
     * Marque le vélo comme volé
     */
    public void voler() {
        this.état = "VOLE";
    }
    
    /**
     * Méthode pour réparer le vélo
     */
    public void reparer() {
        if ("HORS_SERVICE".equals(this.état) || "EN_REPARATION".equals(this.état)) {
            this.état = "DISPONIBLE";
            this.nombreLocations = 0; // Réinitialiser le compteur après réparation
        }
    }
    
    /**
     * Méthode pour mettre le vélo en réparation
     */
    public void mettreEnReparation() {
        this.état = "EN_REPARATION";
    }
    
    // Getters et Setters
    public int getId() { return id; }
    public String getType() { return type; }
    public boolean hasPanier() { return panier; }
    public boolean hasPorteBagages() { return porteBagages; }
    public String getEtat() { return état; }
    public double getPrixBase() { return prixBase; }
    public double getPrixLocation() { return calculerPrixFinal(); }
    public int getNombreLocations() { return nombreLocations; }
    public List<String> getAccessoires() { return accessoires; }
    
    public void setEtat(String état) { this.état = état; }
    public void ajouterAccessoire(String accessoire) { 
        this.accessoires.add(accessoire); 
    }
    
    @Override
    public String toString() {
        return String.format("Vélo{id=%d, type=%s, état=%s, prix=%.2f, locations=%d}", 
                           id, type, état, calculerPrixFinal(), nombreLocations);
    }
}