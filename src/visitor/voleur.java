package VISITOR;

import MODEL.Emplacement;
import MODEL.EmplacementInexistantException;
import MODEL.EmplacementNonVolableException;
import MODEL.Velo;
import MODEL.empltyEmplacementExeption;
import MODEL.veloElectrique;
import MODEL.veloMecanique;
import STATE.DoublonEtatException;
import STATE.disponible;
import STATE.state;
import STATE.vole;
import MODEL.station;

public class voleur extends AbstractVisitorStation {

    public voleur() {}

    public void fix(int index,station s) throws EmplacementInexistantException, EmplacementNonVolableException, empltyEmplacementExeption, DoublonEtatException {
        s.accept(index,this);
    }

    @Override
   public void visit(int indexEmplacement, station station)
        throws EmplacementInexistantException, EmplacementNonVolableException,
               empltyEmplacementExeption, DoublonEtatException {

    // 1) check volable
    if (!station.getListvolable().contains(indexEmplacement)) {
        throw new EmplacementNonVolableException("Emplacement non volable: " + indexEmplacement);
    }

    // 2) get velo
    Emplacement e = station.getEmplacementByIndex(indexEmplacement);
    Velo v = e.getVelo();

    // 3) verif dispo + nbInterval > 2
    state etat = v.getState();
    if (etat == null || !etat.contient(disponible.class)) {
        throw new EmplacementNonVolableException("Velo pas disponible");
    }
    disponible d = etat.getSousEtat(disponible.class);
    if (d == null || d.getNbIntervallesConsecutifs() <= 2) {
        throw new EmplacementNonVolableException("Velo pas assez longtemps disponible");
    }

    // 4) voler + reset
    state nouvelEtat = new vole();
    nouvelEtat.resetIntervalle();
    v.setState(nouvelEtat);

    // 5) emplacement devient vide
    e.liberer();
}


    
}
