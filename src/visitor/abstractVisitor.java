package VISITOR;

import MODEL.centreControle;
import STATE.DoublonEtatException;
import MODEL.Velo;
import STATE.DoublonEtatException;

public abstract class abstractVisitor implements visitor {

   

    public  void visit(Velo velo) throws DoublonEtatException {
        velo.accept(this);
    }
}
