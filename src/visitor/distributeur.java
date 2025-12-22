package VISITOR;

import java.util.List;

import MODEL.DistributionImpossibleException;
import MODEL.PlanInvalideException;
import MODEL.StationIntrouvableException;
import MODEL.centreControle;
import MODEL.plan;
import MODEL.station;
import MODEL.Emplacement;
import MODEL.EmplacementInexistantException;
import MODEL.Velo;
import MODEL.empltyEmplacementExeption;
import MODEL.eplacementAlreadyOccupied;
import STATE.DoublonEtatException;
import STATE.disponible;
import STATE.state;

import MODEL.centreControle;

public class distributeur extends abstractVisitorCentreControle {

    public distributeur() {}

    public void fix(centreControle centre) throws PlanInvalideException, StationIntrouvableException, DistributionImpossibleException, empltyEmplacementExeption, EmplacementInexistantException, DoublonEtatException {this.visit(centre);}

    @Override
    public void visit(centreControle centre)  throws PlanInvalideException, StationIntrouvableException,
                   DistributionImpossibleException, empltyEmplacementExeption, EmplacementInexistantException, DoublonEtatException{

        if (centre == null) {
            throw new IllegalArgumentException("centre null");
        }

        plan p = centre.distribute();
        if (p == null) {
            throw new PlanInvalideException("centre.distribute() a retourné null");
        }

        // Si plan vide, rien a faire : pas une LE DISTRIBUTEUR N4A RIEN A FAIRE 
        if (p.estVide()) {
            return;
        }

        for (plan.Action a : p.getActions()) {

            station source = trouverStation(centre, a.idSource);
            station dest = trouverStation(centre, a.idDestination);

            if (source == null) {
                throw new StationIntrouvableException("station source introuvable: " + a.idSource);
            }
            if (dest == null) {
                throw new StationIntrouvableException("station destination introuvable: " + a.idDestination);
            }
            if (a.nbVelos <= 0) {
                throw new PlanInvalideException("action invalide, nbVelos <= 0 : " + a);
            }

            // Vérifier faisabilité au moment de l'exécution
            List<Integer> retirable = source.getListretirable(); // vélos dispo
            List<Integer> deposable = dest.getListDeposable();   // places vides

            if (retirable.size() < a.nbVelos) {
                throw new DistributionImpossibleException(
                    "action impossible: pas assez de vélos retirables dans " + source.getId()
                    + " demandé=" + a.nbVelos + " dispo=" + retirable.size()
                );
            }

            if (deposable.size() < a.nbVelos) {
                throw new DistributionImpossibleException(
                    "action impossible: pas assez de places deposables dans " + dest.getId()
                    + " demandé=" + a.nbVelos + " libres=" + deposable.size()
                );
            }

            // ExécuSSION DU TRANSFERT  le transfert : déplacer nbVelos vélos un par un
            for (int k = 0; k < a.nbVelos; k++) {

                int idxTake = source.getListretirable().get(0); // on prend le premier dispo
                Emplacement eSource = source.getEmplacementByIndex(idxTake);
                Velo v = eSource.getVelo();

                // rendre l'emplacement source vide
                eSource.liberer();

                // déposer côté destination
                int idxPut = dest.getListDeposable().get(0); // première place libre
                Emplacement eDest = dest.getEmplacementByIndex(idxPut);

                eDest.setVelo(v); // peut lever EmplacementOccupeException

                // quand on dépose, le vélo redevient disponible 
                state newState = new disponible();
                newState.resetIntervalle();
                v.setState(newState);
            }
        }
        
    
    }
    // classe interne pour trouver une station comme le plan est malfait

    private station trouverStation(centreControle centre, String id) {
        if (id == null) return null;
        for (station s : centre.getStationList()) {
            if (id.equals(s.getId())) {
                return s;
            }
        }
        return null;
    }

    
}

