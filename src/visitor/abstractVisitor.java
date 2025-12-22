package VISITOR;

import MODEL.centreControle;
import MODEL.Velo;

public abstract class abstractVisitor implements visitor {

   

    public  void visit(Velo velo){
        velo.accept(this);
    }
}
