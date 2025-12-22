package MODEL;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import STATE.DoublonEtatException;
import STATE.disponible;
import STATE.enReparation;
import STATE.hors_Service;
import STATE.state;
import STRATEGY.ordreStrategie;
import STRATEGY.randomStrategie;
import STRATEGY.strategie_distribution;
import VISITOR.distributeur;

/**
 * Simulation (version bavarde) :
 * java MODEL.Simulation <nbIntervalles> <nbStations> <nbUsers> <strategie>
 * strategie : 0=ordre  1=random
 */
public class Simulation {

    private final Random rnd = new Random();

    private final centreControle centre = new centreControle();
    private final distributeur dist = new distributeur();
    private final List<user> users = new ArrayList<>();

    // ---------------- MAIN CLI ----------------
    public static void main(String[] args) throws Exception {
        if (args.length != 4) {
            System.out.println("Usage: java MODEL.Simulation <nbIntervalles> <nbStations> <nbUsers> <strategie>");
            System.out.println("strategie: 0=ordre 1=random");
            System.out.println("Ex: java MODEL.Simulation 20 5 10 0");
            return;
        }

        int nbT = Integer.parseInt(args[0]);
        int nbS = Integer.parseInt(args[1]);
        int nbU = Integer.parseInt(args[2]);
        int strat = Integer.parseInt(args[3]);

        Simulation sim = new Simulation();
        sim.choisirStrategie(strat);

        sim.creerUsers(nbU);
        sim.creerStations(nbS);

        System.out.println("\n===== ETAT INITIAL =====");
        sim.afficherTout();

        sim.run(nbT);

        System.out.println("\n===== FIN SIMULATION =====");
        sim.afficherTout();
    }

    private void choisirStrategie(int choix) {
        strategie_distribution s;
        if (choix == 0) {
            s = new ordreStrategie();
            System.out.println(">> Strategie choisie: ORDRE (0)");
        } else if (choix == 1) {
            s = new randomStrategie();
            System.out.println(">> Strategie choisie: RANDOM (1)");
        } else {
            System.out.println(">> Strategie inconnue, je mets ORDRE par defaut");
            s = new ordreStrategie();
        }
        centre.setStrategie(s);
    }

    // ---------------- CREATION ----------------
    public void creerUsers(int nbUsers) {
        users.clear();
        for (int i = 0; i < nbUsers; i++) {
            // argent assez large pour louer (sinon tout echoue)
            double argent = 20 + rnd.nextInt(181); // 20..200
            users.add(new user(argent));
        }
    }

    public void creerStations(int nbStations) throws Exception {
        centre.setStationList(new ArrayList<>());

        for (int i = 0; i < nbStations; i++) {
            // contrainte station: 0..15, je prends 8..15 (sinon trop vide)
            int capacite = 8 + rnd.nextInt(8); // 8..15

            // taux d'occupation entre 40% et 80% => pas station vide
            double occ = 0.40 + rnd.nextDouble() * 0.40;

            station st = creerUneStationAleatoire(capacite, occ);
            centre.addStation(st);
        }

        // GARANTIE : si vraiment tout est vide, on force 1 velo dispo quelque part
        forcerAuMoinsUnVeloDispo();
    }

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

            // anciennete aleatoire (important pour volable / hors-service etc.)
            int nb = rnd.nextInt(12); // 0..11
            for (int k = 0; k < nb; k++) etat.incrementerIntervalle();

            Velo v = creerVeloAleatoire(etat);
            emplacements.add(new Emplacement(v, i));
        }

        return new station(emplacements);
    }

    private void forcerAuMoinsUnVeloDispo() {
        try {
            if (centre.getStationList().isEmpty()) return;

            boolean deja = false;
            for (station s : centre.getStationList()) {
                if (!s.getListretirable().isEmpty()) { deja = true; break; }
            }
            if (deja) return;

            // sinon on force dans la 1ere station emplacement 0
            station s0 = centre.getStationList().get(0);
            if (s0.getCapacite() == 0) return;

            // si emplacement 0 vide -> on met un velo disponible
            Emplacement e0 = s0.getEmplacementByIndex(0);
            if (!e0.estOccupe()) {
                Velo v = new veloMecanique(new disponible(), 1.5);
                e0.setVelo(v);
                System.out.println(">> [FORCE] ajout 1 velo dispo en " + s0.getId() + " idx=0");
            }
        } catch (Exception ignore) {
            // si ton Emplacement est relou, tant pis, mais en general ca passe
        }
    }

    private Velo creerVeloAleatoire(state etat) {
        if (rnd.nextBoolean()) return new veloMecanique(etat, 1.5);
        return new veloElectrique(etat, 2.0);
    }

    private state randomEtatInitial() {
        int r = rnd.nextInt(3);
        state s;
        if (r == 0) s = new disponible();
        else if (r == 1) s = new enReparation();
        else s = new hors_Service();
        s.resetIntervalle();
        return s;
    }

    // ---------------- RUN ----------------
    public void run(int nbIntervalles) throws Exception {
        for (int t = 1; t <= nbIntervalles; t++) {
            System.out.println("\n==============================");
            System.out.println("INTERVALLE " + t);
            System.out.println("==============================");

            int nbActions = 3 + rnd.nextInt(10); // 3..12 actions (sinon trop calme)
            for (int k = 0; k < nbActions; k++) {
                actionAleatoire();
            }

            // quelques vols
            volAleatoire();

            System.out.println("-> FIN intervalle: centre analyse + redistribution si besoin");
            try {
                centre.finIntervalle(dist);
            } catch (Exception ex) {
                System.out.println("   [WARN] finIntervalle: " + ex.getClass().getSimpleName() + " : " + ex.getMessage());
            }

            // transitions + increment temps
            appliquerTransitionsEtat();
            incrementerIntervalleEtats();

            afficherResumeStations();
            afficherResumeUsers();
        }
    }

    // ---------------- ACTIONS ----------------
    private void actionAleatoire() {
        if (centre.getStationList().isEmpty() || users.isEmpty()) return;

        station s = centre.getStationList().get(rnd.nextInt(centre.getStationList().size()));
        user u = users.get(rnd.nextInt(users.size()));

        try {
            if (rnd.nextBoolean()) {
                depotAleatoire(u, s);
            } else {
                retraitAleatoire(u, s);
            }
        } catch (Exception ex) {
            // en simu on ignore, mais on peut log vite fait
            // System.out.println("  (action impossible: " + ex.getClass().getSimpleName() + ")");
        }
    }

    private void depotAleatoire(user u, station s) throws Exception {
        if (u.getVeloPossede() == null) return;

        List<Integer> deposables = s.getListDeposable();
        if (deposables.isEmpty()) return;

        int idx = deposables.get(rnd.nextInt(deposables.size()));
        String idV = u.getVeloPossede().getId();

        u.deposit(idx, s);

        System.out.println("DEPOT: user@" + id(u) + " depose " + idV + " a " + s.getId() + " idx=" + idx);
        s.notifierDepot(idx);
    }

    private void retraitAleatoire(user u, station s) throws Exception {
        if (u.getVeloPossede() != null) return;

        List<Integer> ret = s.getListretirable();
        if (ret.isEmpty()) return;

        int idx = ret.get(rnd.nextInt(ret.size()));
        int nbInterv = 1 + rnd.nextInt(5);

        double avant = u.getArgent();
        u.rent(idx, nbInterv, s);

        System.out.println("RETRAIT/LOUE: user@" + id(u)
                + " loue station=" + s.getId() + " idx=" + idx
                + " nbInterv=" + nbInterv
                + " argent " + avant + " -> " + u.getArgent()
                + " velo=" + (u.getVeloPossede() == null ? "null" : u.getVeloPossede().getId()));
        s.notifierRetrait(idx);
    }

    private void volAleatoire() throws DoublonEtatException {
        if (centre.getStationList().isEmpty() || users.isEmpty()) return;

        int nbVols = rnd.nextInt(4); // 0..3
        for (int i = 0; i < nbVols; i++) {
            station s = centre.getStationList().get(rnd.nextInt(centre.getStationList().size()));
            List<Integer> volables = s.getListvolable();
            if (volables.isEmpty()) continue;

            user voleur = users.get(rnd.nextInt(users.size()));
            if (voleur.getVeloPossede() != null) continue;

            int idx = volables.get(rnd.nextInt(volables.size()));
            try {
                voleur.vole(idx, s);
                System.out.println("VOL: user@" + id(voleur) + " vole un velo a " + s.getId() + " idx=" + idx);
                s.notifierVol(idx);
            } catch (Exception ignore) {}
        }
    }

    // ---------------- ETATS ----------------
    private void appliquerTransitionsEtat() {
        for (station s : centre.getStationList()) {
            for (Emplacement e : s.getEmplacements()) {
                if (!e.estOccupe()) continue;

                Velo v;
                try { v = e.getVelo(); }
                catch (Exception ex) { continue; }

                state etat = v.getState();
                if (etat == null) continue;

                // enReparation >=2 -> disponible
                try {
                    enReparation rep = etat.getSousEtat(enReparation.class);
                    if (rep != null && rep.getNbIntervallesConsecutifs() >= 2) {
                        v.setState(new disponible());
                        v.getState().resetIntervalle();
                        System.out.println("ETAT: " + v.getId() + " rep>=2 -> DISPONIBLE");
                        continue;
                    }
                } catch (Exception ignore) {}

                // disponible >=10 -> enReparation (ou hors_Service selon ton sujet)
                try {
                    disponible d = etat.getSousEtat(disponible.class);
                    if (d != null && d.getNbIntervallesConsecutifs() >= 10) {
                        v.setState(new enReparation());
                        v.getState().resetIntervalle();
                        System.out.println("ETAT: " + v.getId() + " dispo>=10 -> EN_REPARATION");
                    }
                } catch (Exception ignore) {}
            }
        }
    }

    private void incrementerIntervalleEtats() {
        for (station s : centre.getStationList()) {
            for (Emplacement e : s.getEmplacements()) {
                if (!e.estOccupe()) continue;
                try {
                    Velo v = e.getVelo();
                    if (v.getState() != null) v.getState().incrementerIntervalle();
                } catch (Exception ignore) {}
            }
        }
    }

    // ---------------- AFFICHAGE ----------------
    public void afficherTout() throws Exception {
        System.out.println("\n--- STATIONS ---");
        for (station s : centre.getStationList()) {
            System.out.println(s.toString());
            System.out.println("  retirable=" + s.getListretirable());
            System.out.println("  deposable=" + s.getListDeposable());
            System.out.println("  volable=" + s.getListvolable());
            System.out.println("  horsServisable=" + s.getListhorsservisable());
        }

        System.out.println("\n--- USERS ---");
        for (user u : users) {
            System.out.println("user@" + id(u)
                    + " argent=" + String.format("%.2f", u.getArgent())
                    + " velo=" + (u.getVeloPossede() == null ? "null" : u.getVeloPossede().getId()));
        }
    }

    private void afficherResumeStations() {
        for (station s : centre.getStationList()) {
            System.out.println("RESUME " + s.getId()
                    + " occ=" + s.getNbOccupes() + "/" + s.getCapacite()
                    + " (" + String.format("%.1f", s.getPourcentageOccupation()) + "%)");
        }
    }

    private void afficherResumeUsers() {
        int avec = 0;
        for (user u : users) if (u.getVeloPossede() != null) avec++;
        System.out.println("USERS: " + users.size() + " total, " + avec + " avec un velo");
    }

    private String id(Object o) {
        return Integer.toHexString(System.identityHashCode(o));
    }
}
