package modele;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Classe représentant le centre de contrôle du système
 */
public class CentreControle {
    private List<Station> stations;
    private List<Vélo> vélos;
    private List<Utilisateur> utilisateurs;
    private int intervalleTemps;
    private int intervalleActuel;
    private Random random;
    
    public CentreControle() {
        this.stations = new ArrayList<>();
        this.vélos = new ArrayList<>();
        this.utilisateurs = new ArrayList<>();
        this.intervalleTemps = 1; // 1 unité de temps par défaut
        this.intervalleActuel = 0;
        this.random = new Random();
    }
    
    /**
     * Ajoute une station au système
     */
    public void ajouterStation(Station station) {
        stations.add(station);
    }
    
    /**
     * Ajoute un vélo au système
     */
    public void ajouterVelo(Vélo vélo) {
        vélos.add(vélo);
        // Essayer de déposer le vélo dans une station aléatoire
        deposerVeloDansStationAleatoire(vélo);
    }
    
    /**
     * Ajoute un utilisateur au système
     */
    public void ajouterUtilisateur(Utilisateur utilisateur) {
        utilisateurs.add(utilisateur);
    }
    
    /**
     * Simule un intervalle de temps
     */
    public void simulerIntervalle() {
        intervalleActuel++;
        System.out.println("\n=== Intervalle " + intervalleActuel + " ===");
        
        // Opérations aléatoires de dépôt/retrait
        effectuerOperationsAleatoires();
        
        // Vérifier les stations problématiques
        verifierStationsProblematiques();
        
        // Vérifier les vélos à réparer
        verifierVelosAReparer();
        
        // Vérifier les risques de vol
        verifierRisquesVol();
        
        // Afficher l'état du système
        afficherEtatSysteme();
    }
    
    /**
     * Effectue des opérations aléatoires de dépôt et retrait
     */
    private void effectuerOperationsAleatoires() {
        int nbOperations = random.nextInt(5) + 1; // 1 à 5 opérations
        
        for (int i = 0; i < nbOperations; i++) {
            if (random.nextBoolean()) {
                // Retrait de vélo
                effectuerRetraitAleatoire();
            } else {
                // Dépôt de vélo
                effectuerDepotAleatoire();
            }
        }
    }
    
    /**
     * Effectue un retrait aléatoire
     */
    private void effectuerRetraitAleatoire() {
        List<Station> stationsAvecVelos = stations.stream()
            .filter(s -> s.getNombreVelos() > 0)
            .toList();
            
        if (!stationsAvecVelos.isEmpty()) {
            Station station = stationsAvecVelos.get(random.nextInt(stationsAvecVelos.size()));
            Vélo vélo = station.retirerVeloAleatoire();
            
            if (vélo != null && !utilisateurs.isEmpty()) {
                Utilisateur user = utilisateurs.get(random.nextInt(utilisateurs.size()));
                if (user.getSolde() >= vélo.getPrixLocation()) {
                    user.louerVelo(vélo);
                    System.out.println("✓ " + user.getNom() + " a loué " + vélo);
                }
            }
        }
    }
    
    /**
     * Effectue un dépôt aléatoire
     */
    private void effectuerDepotAleatoire() {
        List<Utilisateur> usersAvecVelo = utilisateurs.stream()
            .filter(Utilisateur::aUnVeloLoue)
            .toList();
            
        if (!usersAvecVelo.isEmpty()) {
            Utilisateur user = usersAvecVelo.get(random.nextInt(usersAvecVelo.size()));
            Vélo vélo = user.retournerVelo();
            
            if (vélo != null) {
                deposerVeloDansStationAleatoire(vélo);
                System.out.println("✓ " + user.getNom() + " a retourné " + vélo);
            }
        }
    }
    
    /**
     * Dépose un vélo dans une station aléatoire
     */
    private void deposerVeloDansStationAleatoire(Vélo vélo) {
        List<Station> stationsAvecPlace = stations.stream()
            .filter(s -> s.getNombreEmplacementsLibres() > 0)
            .toList();
            
        if (!stationsAvecPlace.isEmpty()) {
            Station station = stationsAvecPlace.get(random.nextInt(stationsAvecPlace.size()));
            station.deposerVelo(vélo);
        }
    }
    
    /**
     * Vérifie les stations problématiques et déclenche la redistribution si nécessaire
     */
    private void verifierStationsProblematiques() {
        List<Station> stationsVides = stations.stream()
            .filter(Station::estVideDepuisTropLongtemps)
            .toList();
            
        List<Station> stationsPleines = stations.stream()
            .filter(Station::estPleineDepuisTropLongtemps)
            .toList();
            
        if (!stationsVides.isEmpty() || !stationsPleines.isEmpty()) {
            System.out.println("! Redistribution nécessaire: " + 
                             stationsVides.size() + " stations vides, " + 
                             stationsPleines.size() + " stations pleines");
            redistribuerVelos();
        }
    }
    
    /**
     * Redistribue les vélos entre les stations (méthode round-robin simple)
     */
    private void redistribuerVelos() {
        System.out.println("Début de la redistribution des vélos...");
        
        // Collecter tous les vélos des stations pleines
        List<Vélo> velosARedistribuer = new ArrayList<>();
        for (Station station : stations) {
            if (station.estPleineDepuisTropLongtemps()) {
                for (Emplacement emp : station.getEmplacements()) {
                    if (emp.isOccupe()) {
                        Vélo vélo = emp.retirerVelo();
                        if (vélo != null) {
                            velosARedistribuer.add(vélo);
                        }
                    }
                }
                station.reinitialiserCompteurs();
            }
        }
        
        // Redistribuer dans les stations vides
        for (Vélo vélo : velosARedistribuer) {
            deposerVeloDansStationAleatoire(vélo);
        }
        
        // Réinitialiser les compteurs des stations vides
        stations.stream()
            .filter(Station::estVideDepuisTropLongtemps)
            .forEach(Station::reinitialiserCompteurs);
            
        System.out.println("Redistribution terminée. " + velosARedistribuer.size() + " vélos redistribués.");
    }
    
    /**
     * Vérifie les vélos qui nécessitent une réparation
     */
    private void verifierVelosAReparer() {
        List<Vélo> velosHorsService = vélos.stream()
            .filter(v -> "HORS_SERVICE".equals(v.getEtat()))
            .toList();
            
        for (Vélo vélo : velosHorsService) {
            System.out.println("! Vélo " + vélo.getId() + " nécessite une réparation");
            // Dans une version complète, on enverrait un réparateur
        }
    }
    
    /**
     * Vérifie les risques de vol
     */
    private void verifierRisquesVol() {
        // Implémentation simplifiée de la détection de vol
        for (Station station : stations) {
            if (station.getNombreVelos() == 1) {
                // Si un vélo est seul depuis 2 intervalles, risque de vol
                Vélo seulVelo = station.getEmplacements().stream()
                    .filter(Emplacement::isOccupe)
                    .map(Emplacement::getVelo)
                    .findFirst()
                    .orElse(null);
                    
                if (seulVelo != null && random.nextDouble() < 0.1) { // 10% de chance de vol
                    seulVelo.voler();
                    System.out.println("! VOL: Vélo " + seulVelo.getId() + " a été volé de la station " + station.getId());
                }
            }
        }
    }
    
    /**
     * Affiche l'état actuel du système
     */
    private void afficherEtatSysteme() {
        System.out.println("\nÉtat du système:");
        System.out.println("Stations: " + stations.size());
        System.out.println("Vélos: " + vélos.size() + " (dont " + 
            vélos.stream().filter(v -> "DISPONIBLE".equals(v.getEtat())).count() + " disponibles)");
        System.out.println("Utilisateurs: " + utilisateurs.size());
        
        for (Station station : stations) {
            System.out.println("  " + station);
        }
    }
    
    // Getters
    public List<Station> getStations() { return stations; }
    public List<Vélo> getVelos() { return vélos; }
    public List<Utilisateur> getUtilisateurs() { return utilisateurs; }
    public int getIntervalleActuel() { return intervalleActuel; }
}
