package MODEL;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import STRATEGY.strategie_distribution;
import VISITOR.distributeur;
import STRATEGY.ordreStrategie;
import STRATEGY.randomStrategie;
import STATE.DoublonEtatException;
import STATE.disponible;
import STATE.enReparation;
import STATE.hors_Service;
import STATE.state;

/*
 * Classe Simulation
 * =================
 *
 * Cette classe permet de simuler le fonctionnement global
 * d'un systeme de velos en libre service.
 *
 * Elle cree des stations et des utilisateurs de maniere aleatoire
 * puis simule plusieurs intervalles de temps.
 *
 * A chaque intervalle :
 *  - des depots et des retraits sont faits au hasard
 *  - certains velos peuvent etre voles
 *  - les etats des velos evoluent automatiquement
 *  - le centre de controle decide si une redistribution est necessaire
 *
 * Cette classe sert surtout a tester que tout le systeme
 * fonctionne correctement ensemble :
 *  - Observer (stations -> centre)
 *  - Strategy (choix de la redistribution)
 *  - Visitor (distributeur, voleur, reparateur)
 *  - gestion des etats et du temps
 */
public class Simulation {

    private final Random rnd;
    private final centreControle centre;
    private final distributeur distributeur;
    private final List<user> users;

    /*
     * Cree une simulation avec un seed et une strategie de distribution.
     * Le seed permet de rejouer la meme simulation plusieurs fois.
     */
    public Simulation(long seed, strategie_distribution strategie) {
        this.rnd = new Random(seed);
        this.centre = new centreControle();
        this.distributeur = new distributeur();
        this.users = new ArrayList<>();

        centre.setStrategie(strategie);
    }

    /*
     * Cree un certain nombre d'utilisateurs avec le meme
     * montant d'argent initial.
     */
    public void creerUsers(int nbUsers, double argentInitial) {
        for (int i = 0; i < nbUsers; i++) {
            users.add(new user(argentInitial));
        }
    }

    /*
     * Cree plusieurs stations de maniere aleatoire.
     *
     * nbStations : nombre de stations a creer
     * capaciteMax : capacite max d'une station (max 15)
     * tauxOccMoyen : pourcentage moyen d'emplacements occupes
     */
    public void creerStationsAleatoires(int nbStations, int capaciteMax, double tauxOccMoyen)
            throws stationnomore15emplacement {

        for (int i = 0; i < nbStations; i++) {
            int capacite = 1 + rnd.nextInt(Math.min(15, Math.max(1, capaciteMax)));
            station st = creerUneStationAleatoire(capacite, tauxOccMoyen);
            centre.addStation(st);
        }
    }

    /*
     * Cree une station avec des emplacements vides ou occupes
     * par des velos avec des etats aleatoires.
     */
    private station creerUneStationAleatoire(int capacite, double tauxOccMoyen)
            throws stationnomore15emplacement {

        List<Emplacement> emplacements = new ArrayList<>();

        for (int i = 0; i < capacite; i++) {

            boolean occupe = rnd.nextDouble() < tauxOccMoyen;

            if (!occupe) {
                emplacements.add(new Emplacement(i));
                continue;
            }

            state etat = randomEtatInitial();
            // on initialise l'anciennete de l'etat du velo
            // cela permet de simuler un systeme qui existe deja
            // et pas uniquement des velos tout neuf
            // on donne un nombre d'intervalles aleatoire
            int nb = rnd.nextInt(12);
            for (int k = 0; k < nb; k++) {
                etat.incrementerIntervalle();
            }

            Velo v = creerVeloAleatoire(etat);
            emplacements.add(new Emplacement(v, i));
        }

        return new station(emplacements);
    }

    /*
     * Cree un velo aleatoire (mecanique ou electrique).
     * Cette methode est a adapter si tu ajoutes d'autres types.
     */
    private Velo creerVeloAleatoire(state etat) {
        if (rnd.nextBoolean()) {
            return new veloMecanique(etat, 1.5);
        } else {
            return new veloElectrique(etat, 2.0);
        }
    }

    /*
     * Choisi un etat initial aleatoire pour un velo.
     */
    private state randomEtatInitial() {
        int r = rnd.nextInt(3);
        state s;

        if (r == 0) s = new disponible();
        else if (r == 1) s = new hors_Service();
        else s = new enReparation();

        s.resetIntervalle();
        return s;
    }

    /*
     * Lance la simulation pour un nombre donne d'intervalles.
     */
    public void run(int nbIntervalles) throws Exception {

        for (int t = 0; t < nbIntervalles; t++) {

            // actions aleatoires dans l'intervalle
            int nbActions = 1 + rnd.nextInt(10);
            for (int k = 0; k < nbActions; k++) {
                actionAleatoire();
            }

            // vols aleatoires
            volAleatoire();

            // evolution automatique des etats
            appliquerTransitionsEtat();

            // fin d'intervalle : redistribution possible
            centre.finIntervalle(distributeur);

            // on incremente les compteurs d'intervalles
            incrementerIntervalleEtats();
        }
    }

    /*
     * Effectue soit un depot soit un retrait aleatoire.
     */
    private void actionAleatoire() {
        if (centre.getStationList().isEmpty() || users.isEmpty()) return;

        station s = centre.getStationList()
                          .get(rnd.nextInt(centre.getStationList().size()));
        user u = users.get(rnd.nextInt(users.size()));

        try {
            if (rnd.nextBoolean()) {
                depotAleatoire(u, s);
            } else {
                retraitAleatoire(u, s);
            }
        } catch (Exception e) {
            // en simulation on ignore si l'action est impossible
        }
    }


    /*
     * Depose le velo d'un utilisateur dans une station si possible.
     */
    private void depotAleatoire(user u, station s) throws Exception {
        if (u.getVeloPossede() == null) return;

        List<Integer> deposables = s.getListDeposable();
        if (deposables.isEmpty()) return;

        int idx = deposables.get(rnd.nextInt(deposables.size()));
        u.deposit(idx, s);
    }

    /*
     * Retire (loue) un velo depuis une station si possible.
     */
    private void retraitAleatoire(user u, station s) throws Exception {
        if (u.getVeloPossede() != null) return;

        List<Integer> ret = s.getListretirable();
        if (ret.isEmpty()) return;

        int idx = ret.get(rnd.nextInt(ret.size()));
        int nbInterv = 1 + rnd.nextInt(5);

        u.rent(idx, nbInterv, s);
    }

    /*
     * Effectue un certain nombre de vols aleatoires. purement almeatoire parmis ceux volable
     */
    private void volAleatoire() throws DoublonEtatException {
        if (centre.getStationList().isEmpty() || users.isEmpty()) return;

        int nbVols = rnd.nextInt(4);

        for (int i = 0; i < nbVols; i++) {
            station s = centre.getStationList()
                              .get(rnd.nextInt(centre.getStationList().size()));

            List<Integer> volables = s.getListvolable();
            if (volables.isEmpty()) continue;

            user voleur = users.get(rnd.nextInt(users.size()));
            if (voleur.getVeloPossede() != null) continue;

            int idx = volables.get(rnd.nextInt(volables.size()));

            try {
                voleur.vole(idx, s);
            } catch (Exception e) {
                // on ignore si impossible
            }
        }
    }

    /*
     * Applique les transitions automatiques d'etats.
     */
    private void appliquerTransitionsEtat() {

        for (station s : centre.getStationList()) {
            for (Emplacement e : s.getEmplacements()) {

                if (!e.estOccupe()) continue;

                Velo v;
                try { v = e.getVelo(); }
                catch (Exception ex) { continue; }

                state etat = v.getState();
                if (etat == null) continue;

                try {
                    enReparation rep = etat.getSousEtat(enReparation.class);
                    if (rep != null && rep.getNbIntervallesConsecutifs() >= 2) {
                        state nv = new disponible();
                        etat.resetSousEtat(enReparation.class);
                        v.setState(nv);
                        continue;
                    }
                } catch (Exception ignore) {}

                try {
                    disponible d = etat.getSousEtat(disponible.class);
                    if (d != null && d.getNbIntervallesConsecutifs() >= 10) {
                        state nv = new enReparation();
                        etat.resetSousEtat(disponible.class);
                        v.setState(nv);
                    }
                } catch (Exception ignore) {}
            }
        }
    }

    /*
     * Incremente de 1 le compteur d'intervalle de l'etat
     * de chaque velo present dans une station.
     */
    private void incrementerIntervalleEtats() {
        for (station s : centre.getStationList()) {
            for (Emplacement e : s.getEmplacements()) {
                if (!e.estOccupe()) continue;

                try {
                    Velo v = e.getVelo();
                    if (v.getState() != null) {
                        v.getState().incrementerIntervalle();
                    }
                } catch (Exception ignore) {}
            }
        }
    }
}
