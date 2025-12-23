package VISITOR;

import MODEL.Velo;
import MODEL.veloElectrique;
import MODEL.veloMecanique;
import STATE.DoublonEtatException;
import STATE.enReparation;
import STATE.hors_Service;
import STATE.state;

public class mecano extends abstractVisitor {

    public mecano() {}

    public void fix(Velo v) throws DoublonEtatException {
        this.visit(v);
    }


   @Override

public void visit(Velo v) throws DoublonEtatException {
    if (v == null) {
        throw new IllegalArgumentException("velo null");
    }

    state etat = v.getState();
    if (etat == null) {
        throw new IllegalStateException("velo sans etat");
    }

    // on verif   ie d'abord que le    velo est bien hors ser    vice (meme si composite)
    if (!etat.contient(hors_Service.class)) {
        throw new IllegalStateException("reparation impossible: le velo n'est pas hors service");
    }

    // on recup l'etat hors service (si d  oublon ca declen  che deja l'exception)
    hors_Service hs = etat.getSousEtat(hors_Service.class);
    if (hs == null) {
        // normalement impossible si contient==true, mais ca gere secure
        throw new IllegalStateException("reparation impossible: hors service introuvable");
    }

    // on passe en enReparation + reset intervalle
    enReparation rep = new enReparation();
    rep.resetIntervalle();
    v.setState(rep);
}


    
}
