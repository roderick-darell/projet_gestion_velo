package VISITOR;

import MODEL.Velo;
import MODEL.veloElectrique;
import MODEL.veloMecanique;
import STATE.DoublonEtatException;

public interface visitor {
    void visit(Velo v) throws DoublonEtatException;
    
}
